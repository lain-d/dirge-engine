# Dirge Engine

Endless doom metal, written and played in the browser. Every track is generated on the spot: riffs, song structure, drum kit, amp, vocal lines and cover art. All of the sound is synthesized in JavaScript with the Web Audio API; there are no samples.

Play it at **https://lain-d.github.io/dirge-engine/**, or open `index.html` in a browser.

## Styles

Traditional, funeral, sludge, stoner, drone, death‑doom and epic doom, or Auto mix to rotate through them. Full tracks run roughly 8–11 minutes (13–18 for funeral and drone), and there are Short and Epic lengths too.

## Sound

- **Realistic** (default): modelled guitar and bass strings (extended Karplus‑Strong with stiffness and pick position) into an amp with a noise gate and speaker cabinet; drums built from drumhead and cymbal resonances; vocals sung by recorded singers (growls, a demonic low voice, screams and clean singing; the voice is re-pitched and stretched to each line), with a physically modelled voice as an alternative under Voice: Synthesized; rotary and pipe organ with tape flutter; a mix stage and a mastering chain.
- **Sampled bass and drums** (optional, under Bass and Drums): a recorded 5-string bass played through the same amp and cabinet, and a recorded acoustic kit whose toms and snare are tuned per song.
- **16‑bit**: the original oscillator sound, like a 90s game soundtrack.

## Playback

**Buffered** playback renders the music about 40 seconds ahead in the background and plays finished audio, so it doesn't break up on slower devices. **Live** schedules the audio in real time.

## Export

Each track exports as WebM (Opus) or WAV (in a .zip). Long tracks are rendered in chunks, so they don't run out of memory.

## Credits

Recorded vocals come from the [Extreme Metal Vocals Dataset (EMVD)](https://doi.org/10.5281/zenodo.8406322) by Modan Tailleur, Julien Pinquier, Laurent Millot, Corsin Vogel and Mathieu Lagrange, licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The excerpts used here are trimmed, level-matched and MP3-encoded; in use they are re-pitched, time-stretched and filtered.

Sampled bass: Karoryfer Samples [Black And Blue Basses](https://github.com/sfzinstruments/karoryfer.black-and-blue-basses), CC0. Sampled drums: Karoryfer Samples [Big Rusty Drums](https://github.com/sfzinstruments/karoryfer.big-rusty-drums), CC0.
