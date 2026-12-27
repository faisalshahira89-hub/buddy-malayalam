# Buddy Malayalam Edition — Motionmaxxing Promo Film (Part 1)

## Concept & Direction
- **One idea:** *"Don't touch your phone — just say it, and nothing sends without your Approve tap."*
- **Visual world:** Warm architectural stone-paper (`#F2EFE9`) alternating with deep obsidian (`#0D1117`), anchored by Signal Emerald (`#0B8A5E` / `#27E59B`). Built with the `motionmaxxing` GSAP seek-safe runtime (`runtime/motion.js`), zero HUD chrome, zero progress bars, zero slide-deck fades.
- **Voice & Sound:** Original deep baritone Malayalam male narrator (`edge-tts` `ml-IN-MidhunNeural` with cinema-trailer EQ, subtle pitch/compression mastering) — **no celebrity voice cloning**. Mixed with a synthesized drone/pulse bed, deliberate silence ducks before hero reveals (`18.95–19.30 s`, `22.40–23.05 s`), and low-end sub-impacts synced to cuts (`0.02, 4.90, 14.70, 23.07, 29.70 s`).
- **Attribution:** Open-source base `ghorbelhamdi/buddy-android` (Apache-2.0), Malayalam edition by `faisalshahira89-hub/buddy-malayalam`.

## Beat Structure (`1080×1920`, `30 fps`, `34.80 s`, `1,044` frames)
1. **0.00–4.90 s (Hook):** Kinetic Malayalam headline *"നിങ്ങളുടെ ഫോൺ ഇനി തൊടേണ്ട."* followed by *"പറഞ്ഞാൽ മതി."* in emerald.
2. **4.90–11.30 s (Identity):** Buddy emerald squircle mark pops in with *"Buddy"* and Malayalam subtitle explaining it is an open-source Malayalam voice phone agent.
3. **11.30–14.70 s (Command):** Input sheet whips in and fast-types *"രാഹുലിന് 10 മിനിറ്റിൽ എത്തുമെന്ന് അയക്ക്"* across two clean lines, then dives forward into the app view.
4. **14.70–19.30 s (Illustrative Proof):** Dark chat mock (*illustrative UI*) showing an incoming message from Rahul and Buddy fast-typing the Malayalam reply.
5. **19.30–24.30 s (Safety Hero Moment):** Dim backdrop + *"Confirm before sending"* sheet; oversized cursor glides to the corner of `Approve`, presses (`lag: 1`), and cuts cleanly to *"✓ Approved & Sent"* at `23.07 s`.
6. **24.30–29.70 s (Value Props):** Stone-paper reset: *"റൂട്ട് വേണ്ട."*, *"100% ഫ്രീ."*, *"ഇംഗ്ലീഷ് മെനു. മലയാളം ശബ്ദം."*
7. **29.70–34.80 s (Part 2 Close):** Obsidian close with rotating/scaling emerald mark and *"പാർട്ട് ടൂ ഉടൻ / ഫുൾ സെറ്റപ്പ് · ഫോളോ ചെയ്യൂ"*.

## Real vs Illustrative
- **Real:** Buddy Malayalam Edition (`v3.0.3-ml`) genuinely keeps a 100% English UI with Malayalam/Manglish AI voice & replies, requires no root, defaults to free `OpenCode`, and includes human-in-the-loop safety confirmation via `Guard.java`.
- **Illustrative:** The WhatsApp conversation mock (`Rahul` — *"എടാ, എവിടെ എത്തി?"* / *"ഞാൻ 10 മിനിറ്റിൽ എത്തും"*) and confirmation dialog in Beats 4–5 are rendered motion-graphics illustrations, not a live phone screen capture.

## Environment Limitations
- CPU-only VM (no GPU, no `ELEVENLABS_API_KEY`, no `SARVAM_API_KEY`, no `GEMINI_API_KEY`, no HyperFrames CLI, no Codex image generation).
- Voice uses free `edge-tts` (`ml-IN-MidhunNeural`) rather than ElevenLabs or a GPU-hosted VoiceStudio / IndicF5 model.

## Gate Results (Measured Directly — No Unverified Claims)
### `node lint.mjs index.html`
- **GATE G5 (no page chrome): PASS** (15/15 checks passed across 36 samples: `C1–C7`, `D1`, `P1`, `T1`, `V1–V5` all `PASS`).

### `python3 look.py final.mp4 --out look-final --expect 34.8 --expect-audio --hold-warn 1.4`
- **G0 (render exists & matches duration + audio): PASS** (`duration 34.80 s matches --expect 34.80 s; audio stream present`, `h264`, `1080×1920`, `30.000 fps`, `1044` frames, `5,538,617` bytes).
- **G2 (no empty frame): PASS** (`no run of > 3 flat frames`).
- **G3 (end card hold, CTA share): FAIL (threshold caveat)** — script reports `end hold 4.20 s > 1.40 s; final shot 5.10 s = 15 % of the film (<= 25 %)`. Cause: `static-ish` counts whole-frame mean luma diff `< 0.35/255` over `30.57–34.80 s`; the small emerald mark (`#b7mark`) rotates `0°→22°` and scales `1.0→1.24` on dark obsidian up to `33.9 s`, which is clearly visible on the contact sheet (`31.53 s` vs `33.70 s`). Actual picture-unchanged stretch in `still.txt` is `33.900–34.800 s` (`0.90 s`).
- **G1 (proof readable) & G4 (one hero per frame):** Verified visually on `look-final/sheet.jpg` and `look-final/mid.jpg` — zero overlapping text, cursor stays clear of `"Approve"`, `"Approved & Sent"` sits cleanly below the outgoing bubble.
- **Audio:** `aac 48000 Hz stereo`, `191.5 kbps`, integrated `-14.7 LUFS`, `LRA 3.4 LU`, true peak `-2.0 dBFS`, audible `0.02–34.67 s` (`100%`), `73` sound onsets, cut sync `4 of 7 cuts` within `±80 ms` (`57%`; chance level ~`34%`), near misses: `11.30 s (+90 ms)`, `23.07 s (-147 ms)`, `24.30 s (+130 ms)`.
- **Motion:** Mean frame-to-frame luma change `1.0/255` (human-made reference band: median `6.8`, IQR `4.4–9.8`) — driven by clean editorial typography holds on flat stone-paper/obsidian grounds rather than dense background textures.

## Contact Sheet (`look-final/sheet.jpg`) Frame Notes
1. `01.07 s` — Stone-paper hook displays *"നിങ്ങളുടെ ഫോൺ ഇനി തൊടേണ്ട."* centered with emerald emphasis on *"തൊടേണ്ട."*
2. `03.23 s` — *"പറഞ്ഞാൽ മതി."* sits cleanly beneath the headline with wide spacing and zero overlap.
3. `05.43 s` — Cut to Buddy emerald squircle mark and *"Buddy"* wordmark centered on stone paper.
4. `07.60 s` — Malayalam subtitle explaining the open-source voice agent appears neatly below *"Buddy."*
5. `09.77 s` — Calm hold on the identity lockup before exit transition.
6. `11.93 s` — White command card enters from the right, typing *"രാഹുലിന് 10 മിനിറ്റിൽ |"* with an emerald cursor.
7. `14.13 s` — Full command wraps cleanly across two lines with zero horizontal overflow.
8. `16.30 s` — Cut to dark WhatsApp illustration with Rahul's incoming text and Buddy starting to type the reply.
9. `18.47 s` — Typed Malayalam reply sits complete in the input bar prior to confirmation.
10. `20.63 s` — Dim overlay with *"Confirm before sending"* sheet centered above the dimmed chat.
11. `22.83 s` — Cursor parks on the corner of the emerald `Approve` button, leaving the full label legible.
12. `25.00 s` — Sharp reset to stone paper showing *"റൂട്ട് വേണ്ട."*
13. `27.17 s` — *"100% ഫ്രീ."* lands below in emerald.
14. `29.33 s` — *"ഇംഗ്ലീഷ് മെനു. മലയാളം ശബ്ദം."* completes the value-prop triad cleanly.
15. `31.53 s` — Obsidian close showing the emerald mark mid-rotation, *"പാർട്ട് ടൂ ഉടൻ"*, and *"ഫുൾ സെറ്റപ്പ്."*
16. `33.70 s` — Final resolved frame with the mark clearly larger and rotated clockwise, *"ഫുൾ സെറ്റപ്പ് · ഫോളോ ചെയ്യൂ"* complete.

## Possible Next Improvements
- Swap in a human-recorded voiceover or consented TTS API (`Sarvam AI` / `ElevenLabs` / `Gemini TTS`) for warmer conversational Malayalam cadence.
- Replace the illustrative Beats 4–5 chat mock with a real recorded screen capture from an Android phone running `Buddy v3.0.3-ml`.
- Tighten background motion between beats (e.g., subtle grain/light drift or animated audio waveform) to lift mean luma change closer to the human reference band (`4.4–9.8/255`) and push whole-frame end-hold delta above `0.35/255`.
- Build **Part 2 (Full Setup Guide)** in the same `motionmaxxing` visual system.
