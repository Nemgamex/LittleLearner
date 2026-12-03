# Little Learner for Android — v1 source prototype
Native Android Java app for Xiaomi Pad 6 / HyperOS. No internet permission in the app. TTS engines may independently require connectivity. Android 8+; target API 34. Not an APK; Android build and real device testing remain necessary.

## Build on GitHub (no PC required)
1. Create a private GitHub repository. Extract this ZIP on the tablet. Upload the contents of the LittleLearner folder to the repository root, preserving directories (including `.github/workflows/build.yml`). GitHub browser upload may not preserve hidden folders on Android; use a Git client or create the workflow file at its full path manually.
2. Open Actions → Build Android APK → Run workflow (or a push triggers it).
3. After success, download the LittleLearner-APK artifact, unzip, and open app-debug.apk. Allow install from the selected file manager if prompted. This is a debug-signed personal-use build, not a Play Store release. Keep the same signing key for updates; uninstalling deletes local content. GitHub runners may generate a different debug key per run.

## Parent operation
Set a device PIN/password first. Parent settings require Android credential confirmation. Choose language, 2–4 answers, 5–15 minute session and speaking speed. Add/edit/delete questions, select four local images or type letters/emoji, mark correct answer, choose English or Malayalam, preview TTS, generate saved WAV, upload or record audio. Start with 2 options for a toddler. Default starter bank: 70 items (24 bilingual vocabulary, 26 English letters, 20 bilingual numbers). Audio and media are stored privately; no backup/export in this version.

## Lock-screen behavior
Switch enables a persistent public notification shortcut, NOT a true lock-screen widget. It attempts to open a separate restricted play activity with showWhenLocked; device may require unlocking first, or hide notifications. It does not dismiss keyguard or bypass authentication. No parent editor, file chooser or external link in play activity. Switch off cancels notification; does not restart notification after reboot. Use system screen pinning manually when unlocked, with require PIN to unpin. This is not a kiosk/device-owner app. Supervise child and test access boundaries. Keep lock-screen notifications enabled in HyperOS if desired.

## Tablet test checklist
- Set device PIN, open parent settings and verify credential prompt.
- Test Malayalam TTS; if missing install compatible voice data or record/upload. Generate WAV, save question, turn on airplane mode and verify replay.
- Add four pictures, save, restart and play. Confirm right answer, three wrong taps (including repeat taps), automatic reveal and next question.
- Check 2/3/4 option layouts in landscape and portrait. Test session expiration.
- Enable lock shortcut, lock tablet and tap notification; check device remains locked after Back/Home. If unlock required, use manual screen pinning instead. Turn shortcut off and check notification disappears.
- Validate audio, app switching, microphone permission and image selection. No real device test was performed.

## Limitations
Java syntax parsed; Android compiler/build and device tests not run here (SDK unavailable). Synthesized cat-like sound and applause, emoji-based starter pictures; not recordings or full cartoon art. No custom categories, backup/export, camera capture, native lock-screen widget, or independent pitch/voice selection in this initial source version. Parent authentication uses device credentials rather than separate PIN.
