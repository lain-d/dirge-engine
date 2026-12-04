package io.github.laind.dirge;

import android.app.Activity;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setAllowFileAccess(true);
        s.setAllowFileAccessFromFileURLs(true);
        s.setAllowUniversalAccessFromFileURLs(true);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        web.addJavascriptInterface(new Saver(), "DirgeAndroid");
        setContentView(web);
        if (state != null) web.restoreState(state);
        else web.loadUrl("file:///android_asset/index.html");
    }

    // Audio keeps playing with the screen off or the app in the background:
    // the WebView is deliberately not paused in onPause.
    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }

    @Override
    protected void onDestroy() {
        web.destroy();
        super.onDestroy();
    }

    void keepAwake(boolean on) {
        runOnUiThread(() -> {
            if (on) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        });
    }

    class Saver {
        private final Map<Integer, OutputStream> open = new HashMap<>();
        private final Map<Integer, String> names = new HashMap<>();
        private int next = 1;

        @JavascriptInterface
        public synchronized int begin(String name, String mime) {
            try {
                OutputStream os;
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues v = new ContentValues();
                    v.put(MediaStore.MediaColumns.DISPLAY_NAME, name);
                    v.put(MediaStore.MediaColumns.MIME_TYPE, mime);
                    v.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                    Uri uri = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
                    os = getContentResolver().openOutputStream(uri);
                } else {
                    File dir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (dir != null) dir.mkdirs();
                    os = new FileOutputStream(new File(dir, name));
                }
                int id = next++;
                open.put(id, os);
                names.put(id, name);
                return id;
            } catch (Exception e) {
                toast("Could not save " + name);
                return -1;
            }
        }

        @JavascriptInterface
        public synchronized void append(int id, String b64) {
            OutputStream os = open.get(id);
            if (os == null) return;
            try {
                os.write(Base64.decode(b64, Base64.DEFAULT));
            } catch (Exception e) {
                close(id);
                toast("Save failed");
            }
        }

        @JavascriptInterface
        public synchronized void end(int id) {
            String name = names.get(id);
            if (close(id) && name != null) toast("Saved to Downloads: " + name);
        }

        @JavascriptInterface
        public void keepAwake(boolean on) {
            MainActivity.this.keepAwake(on);
        }

        private boolean close(int id) {
            OutputStream os = open.remove(id);
            names.remove(id);
            if (os == null) return false;
            try { os.close(); return true; } catch (Exception e) { return false; }
        }

        private void toast(String msg) {
            runOnUiThread(() -> Toast.makeText(MainActivity.this, msg, Toast.LENGTH_LONG).show());
        }
    }
}
