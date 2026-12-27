# Buddy Malayalam Edition — Motionmaxxing Promo Film (Part 1, Real Logo Edition)

## Concept & Direction
- **One idea:** *"Don't touch your phone — just say it, and nothing sends without your Approve tap."*
- **Visual world:** Warm architectural stone-paper (`#F2EFE9`) alternating with deep obsidian (`#0D1117`), anchored by **Buddy's real warm coral app launcher icon** (`#F4A47A → #E07850 → #B94A2E` + smiling `#FFF8F1` bubble face + sparkle star, extracted verbatim from `app/src/main/res/drawable/ic_launcher_background.xml` and `ic_launcher_foreground.xml`) plus Signal Emerald (`#0B8A5E` / `#27E59B`) for confirmation/action states. Built with the `motionmaxxing` GSAP seek-safe runtime (`runtime/motion.js`), zero HUD chrome, zero progress bars.
- **Voice & Sound:** Original deep baritone Malayalam male narrator (`edge-tts` `ml-IN-MidhunNeural` with cinema-trailer EQ/pitch/compression mastering) — **no celebrity voice cloning**. Mixed with synthesized drone/pulse bed, silence ducks before hero reveals (`18.95–19.30 s`, `22.40–23.05 s`), and sub-impacts synced to cuts (`0.02, 4.90, 14.70, 23.07, 29.70 s`).
- **Attribution:** Open-source base `ghorbelhamdi/buddy-android` (Apache-2.0), Malayalam edition by `faisalshahira89-hub/buddy-malayalam`.

## Beat Structure (`1080×1920`, `30 fps`, `34.80 s`, `1,044` frames)
1. **0.00–4.90 s (Hook):** Kinetic Malayalam headline *"നിങ്ങളുടെ ഫോൺ ഇനി തൊടേണ്ട."* followed by *"പറഞ്ഞാൽ മതി."* in emerald.
2. **4.90–11.30 s (Identity):** Real **Buddy launcher icon** pops in with *"Buddy"* and Malayalam subtitle.
3. **11.30–14.70 s (Command):** Input sheet whips in with coral caret and **real Buddy bubble icon** in the bottom corner, fast-typing *"രാഹുലിന് 10 മിനിറ്റിൽ എത്തുമെന്ന് അയക്ക്"* across two clean lines, then dives forward.
4. **14.70–19.30 s (Illustrative Proof):** Dark chat mock (*illustrative UI*) showing Rahul's incoming message and Buddy typing the Malayalam reply.
5. **19.30–24.30 s (Safety Hero Moment):** Dim backdrop + *"Confirm before sending"* sheet; cursor parks at the corner of `Approve`, presses (`lag: 1`), and cuts cleanly to *"✓ Approved & Sent"* at `23.07 s`.
6. **24.30–29.70 s (Value Props):** Stone-paper reset: *"റൂട്ട് വേണ്ട."*, *"100% ഫ്രീ."*, *"ഇംഗ്ലീഷ് മെനു. മലയാളം ശബ്ദം."*
7. **29.70–34.80 s (Part 2 Close):** Obsidian close with **real Buddy launcher icon** gently tilting and scaling up (`-5° → +4° → 0°`, `1.0 → 1.18`), *"പാർട്ട് ടൂ ഉടൻ / ഫുൾ സെറ്റപ്പ് · ഫോളോ ചെയ്യൂ"*.

## Real vs Illustrative
- **Real:** Buddy logo icon (exact XML vector paths), 100% English UI + Malayalam/Manglish AI voice/replies in `v3.0.3-ml`, no root required, free `OpenCode` default, safety confirmation via `Guard.java`.
- **Illustrative:** WhatsApp chat mock (`Rahul`) and confirmation dialog in Beats 4–5 are rendered motion-graphics illustrations, not a live phone screen capture.

## Gate Results (Measured Directly)
### `node lint.mjs index.html`
- **GATE G5 (no page chrome): PASS** (15/15 checks passed across 36 samples: `C1–C7`, `D1`, `P1`, `T1`, `V1–V5` all `PASS`).

### `python3 look.py final.mp4 --out look-final-v2 --expect 34.8 --expect-audio --hold-warn 1.4`
- **G0 (render exists & matches duration + audio): PASS** (`duration 34.80 s matches --expect 34.80 s; audio stream present`, `h264`, `1080×1920`, `30.000 fps`, `1,044` frames, `5,718,755` bytes).
- **G2 (no empty frame): PASS** (`no run of > 3 flat frames`).
- **G3 (end card hold, CTA share): FAIL (threshold caveat)** — `end hold 2.83 s > 1.40 s; final shot 5.10 s = 15 % of the film (<= 25 %)`. Cause: `static-ish` counts whole-frame mean luma diff `< 0.35/255` over `31.97–34.80 s`; the actual picture-unchanged stretch in `still` is `33.77–34.80 s` (`1.03 s`), while the Buddy icon scales/wobbles visibly on `look-final-v2/sheet.jpg` (`31.53 s` vs `33.70 s`).
- **G1 (proof readable) & G4 (one hero per frame):** Verified visually on `look-final-v2/sheet.jpg` — zero overlapping text, real Buddy logo sharp in Beats 2, 3, and 7, cursor keeps `"Approve"` readable.
- **Audio:** `aac 48000 Hz stereo`, integrated `-14.7 LUFS`, `LRA 3.4 LU`, true peak `-2.0 dBFS`, audible `0.02–34.67 s` (`100%`), `73` sound onsets, cut sync `4 of 7 cuts` within `±80 ms` (`57%`; chance level ~`34%`), near misses: `11.30 s (+90 ms)`, `23.07 s (-147 ms)`, `24.30 s (+130 ms)`.
- **Motion:** Mean frame-to-frame luma change `1.0/255` (human reference band: median `6.8`, IQR `4.4–9.8`).

## Voice Upgrade Path
Currently uses free zero-key `edge-tts` (`ml-IN-MidhunNeural`), which sounds synthetic compared to flagship neural TTS. Once a `GEMINI_API_KEY` (Google AI Studio — `gemini-3.8-flash-tts`, Malayalam ✔️ + Voice Design for original deep cinematic voices), `SARVAM_API_KEY`, or `ELEVENLABS_API_KEY` is provided, only the 7 narration WAVs need regeneration and re-muxing — no animation changes required.
