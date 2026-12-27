# Redmi XiaoAi touch screen speaker 8 (X08C, mi_x08c, China, Android 9)

Redmi XiaoAi touch screen speaker 8 (product `mi_x08c`, brand XiaoAiTongXue, manufacturer XiaoMi,
MediaTek MT8167), Android 9 (API 28), build `mi_x08c-userdebug 9 PPR1.180610.011 627 dev-keys`,
1280x800 touch screen. No remote, no navigation bar, no HDMI or tuner.

| File | What it is |
|---|---|
| `debloat.txt` | The 10 packages that were disabled, grouped and commented |
| `config.json` | Launcher profile: hidden Inputs pill, bottom-swipe Home, app library, lock screen |
| `README.md` | this page |

## Home and navigation

The stock XiaoAi/Mico home (`com.xiaomi.micolauncher`) is in the list; apply the list only after
the launcher is installed and confirmed as Home. With no remote or navigation bar, the way back to
Home is MiSystemUI's bottom-edge swipe up, which sends the broadcast
`com.xiaomi.lx04.SYSTEM_UI_OPERATION` (`KEY_OPERATION=home`). `config.json` sets
`mico_gesture_home: true` so the launcher answers it and comes back to the front. The launcher
process must be alive for the gesture to work.

## Apply

All commands run from the repo root.

```bash
export TV_HOST=<speaker ip>
tools/disable.sh examples/redmi-x08c/debloat.txt
tools/theme.sh examples/redmi-x08c
```

`config.json` sets:

- `show_inputs_pill: false` - the speaker has no HDMI or TV inputs, so the Inputs pill is hidden.
- `mico_gesture_home: true` - bottom-edge swipe up returns to Home.
- `library_button`, `app_library` and `library_apps` - the app library, seeded with Mico AI,
  gallery, settings and ADB Wi-Fi.
- `app_library_selection: true` - pressing an app in the library toggles it on Home: an app on
  Home is removed, a missing one is added back.
- `hidden_apps` - the stock MicoLauncher and the unused TV/gallery apps stay out of the grid.
- `home_idle_screensaver_*` - after one idle minute Home starts the system lock screen
  (`com.xiaomi.mico.screensaver.lock`).

## Undo

```bash
tools/restore.sh examples/redmi-x08c/debloat.txt com.xiaomi.micolauncher
tools/theme.sh --reset
```

A one-day list from December 2026, not a several-day soak.
