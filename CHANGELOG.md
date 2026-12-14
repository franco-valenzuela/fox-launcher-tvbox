# Changelog

## 2.4.0

**Fox Launcher**

- **Free storage on the home screen.** The top bar now shows how much storage is left, next to the free RAM. Below 1 GB it turns amber and a "Free storage" button appears. The button opens Android's Storage screen, where you can clear the cached data of every app. Android lets only system apps clear that cache by themselves. A box that runs out of storage stalls and restarts, which is what happened on the test box when a large app download filled it.
- **Free storage is read from the kernel.** Some box firmwares report more storage than the box has, the same way they report 4 GB of RAM on a 1 GB box. The launcher now asks the kernel directly and shows the real figure.
- **The launcher gives memory back while another app is open.** When you open an app, the launcher drops the large home-row pictures and lets its memory shrink, from about 30 MB to about 13 MB on the test box. The pictures come back when you return to the home screen.

## 2.3.1

**Fox Launcher**

- **The volume keys change the media volume in every app.** YouTube for Android TV takes the volume keys and does nothing with them, so the volume did not move while it was on screen. A small accessibility service now handles the volume keys before any app. It is turned on once over adb; the commands are at the top of `VolumeKeys.java`.

## 2.3.0

**Fox Launcher**

- **Apps left in the background are closed.** When you come back home, the launcher closes the app you just left, and Android keeps no other app cached behind the one on screen. An app that is playing or downloading keeps running, because Android does not let the launcher close it. The new "Apps de fondo" button in the top bar turns this off and on.
- **The launcher stays in memory.** A small service with a hidden notification keeps it loaded, so Home answers at once even when memory is short. The same service sets the background rule again after every restart.
- **New "Info" entry in an app's menu.** It shows the app's size, data and cache, how much memory it uses, a button to close it and a button to Android's own app screen. On the test box that screen stayed on "Calculando..." with 0 B for minutes. Info answers at once, and says so after 10 seconds if Android does not answer.
- **The volume keys change the media volume on the home screen.** Before, they changed the notification volume (the bell).
- The old "Info de la app" entry is gone. Info has a button to the same screen.

**The prompt**

- Fix E grants the permission the background rule needs, after asking.

## 2.2.0

The prompt no longer uses root. The APK did not change: it is the 2.1.0 file.

**The prompt**

- **No root, no system files.** Everything the prompt does is a setting or an app turned off, and a factory reset from Settings undoes all of it.
- The fixes that need root moved out of the prompt into a manual guide, [extras that need root](docs/root/ROOT-FIXES.md): compressed memory (zram), the compile loop at every power-on, the advertising block for Android older than 9 (iptables), turning the HDMI output off and on, and freeing memory when the box is idle. The start-up script template moved with them to `docs/root/boot-hook.sh`.
- The fixes are now A to F: factory apps, animations, advertising addresses (Android 9 and newer), clock, Fox Launcher, picture size. The picture size change shows after the next restart.
- `tools/privacy-scan` now also fails if `PROMPT.md` mentions root.

## 2.1.0

**Fox Launcher**

- **The time an app was used is no longer lost when the box is switched off.** Android only counts a session when the app leaves the screen, so a film watched until the box was unplugged counted as "less than 1 minute". The launcher now writes the open session down every minute and settles it at the next start. At most one minute is lost.
- **The name of the app in focus sits in its own framed box, centred**, with the usage line under it. It no longer hangs under the clock.

**The prompt**

- **New fix H: make the picture fill the screen.** Some boxes shrink everything they draw and leave a black border on all four sides. The prompt now checks for it, sets the picture back to full size, and explains that the change shows after a restart or after the HDMI output is turned off and on.
- The findings and the undo guide describe the same problem as it was on the test box.

## 2.0.0

First public release.

**The prompt**

- One prompt that connects to the box, saves a copy, checks it, reports in plain words and applies only the fixes the owner accepts.
- Fixes: turn off factory apps, compressed memory (zram), the compile loop at every power-on, animations, advertising addresses, the clock, and Fox Launcher.
- Safety rules: never uninstall, protected Android packages, a copy before every edit, a measurement before and after, an undo guide at the end.

**Fox Launcher**

- Clock with seconds and the date.
- Home row with up to five apps chosen by the owner. With one or two apps the cards stretch.
- List of all other apps, most used first.
- Name and usage of the app in focus: last opened, last closed, total time.
- Background in the colour of the app in focus.
- Menu on a half-second hold of OK: open, add to Home, replace, move, app info, hide, uninstall.
- Edit mode from the pencil: add, grab, move, take out.
- Key hints at the bottom that follow the focus.
- Buttons for Wi-Fi, free memory and the device settings. Free memory shown in colour when it is low.
- Spanish and English.
- No Internet permission. About 37 KB.

**Known limits**

- Tested on one box (RK3229, Android 7.1.2, 1 GB).
- English launcher texts were not seen on a real box.
- `launcher/build.ps1` is tested on Windows only.
