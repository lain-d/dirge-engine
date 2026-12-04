# Dirge Engine

Endless doom metal, written and played in the browser. Every track is generated on the spot: riffs, song structure, drum kit, amp, vocal lines and cover art. All of the sound is synthesized in JavaScript with the Web Audio API; there are no samples.

Open `index.html` in a browser (or serve the folder, for example with GitHub Pages) and press play.

## Styles

Traditional, funeral, sludge, stoner, drone, death‑doom and epic doom, or Auto mix to rotate through them. Full tracks run roughly 8–11 minutes (13–18 for funeral and drone), and there are Short and Epic lengths too.

## Sound

- **Realistic** (default): modelled guitar and bass strings (extended Karplus‑Strong with stiffness and pick position) into an amp with a noise gate and speaker cabinet; drums built from drumhead and cymbal resonances; a vocal‑cord and vocal‑tract voice for growls, a demonic low voice, screams and clean singing; rotary and pipe organ with tape flutter; a mix stage and a mastering chain.
- **16‑bit**: the original oscillator sound, like a 90s game soundtrack.

## Playback

**Buffered** playback renders the music about 40 seconds ahead in the background and plays finished audio, so it doesn't break up on slower devices. **Live** schedules the audio in real time.

## Export

Each track exports as WebM (Opus) or WAV (in a .zip). Long tracks are rendered in chunks, so they don't run out of memory.
