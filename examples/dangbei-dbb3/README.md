# Dangbei DBB3 (当贝超级盒子 B3 Pro, galilei, Amlogic S922X, China market, Android 9)

Dangbei DBB3 (model_number B3432, device galilei, manufacturer Droidlogic), Android 9 (API 28),
build `galilei-user 9 PPR1.180610.011 20221107 release-keys`. HDMI output only: no `tv_input`, no
tuner. The Clean Your TV launcher replaces the stock Dangbei Home.

| File | What it is |
|---|---|
| `debloat.txt` | The 10 packages that were disabled, grouped and commented |
| `config.json` | Inputs panel, app library (press toggles Home) and its seeded apps |
| `README.md` | this page |

## Apply

All commands run from the repo root.

```bash
export TV_HOST=<box ip>
tools/disable.sh examples/dangbei-dbb3/debloat.txt
```

Install the launcher and make it Home first (see [PROMPT.md](../../PROMPT.md) and
[launcher/build-and-install.sh](../../launcher/build-and-install.sh)). The stock Home
`com.dangbei.leard.leradlauncher` is in the list, so apply the list only after
`dumpsys activity activities | grep mFocusedApp` shows `com.gathin.tvhome`.

Push the profile (or push it again after any change):

```bash
tools/theme.sh examples/dangbei-dbb3
```

## Keep the launcher alive on HOME

Dangbei's system_server memory cleaner (logcat tag `sgq`) force-stops packages that are not in its
`process_protect_list_info` table whenever HOME returns to the desktop, including the new Home
app. Add a row for `com.gathin.tvhome`:

```bash
tools/tv.py 'content insert --uri content://com.dangbei.dangbeiref.data/process_protect_list_info --bind appPackageName:s:com.gathin.tvhome'
```

The row survived a reboot on this box. Dangbei's server can overwrite the table later; if HOME
starts cold-starting the launcher again, insert the row again.

## Inputs

The box has no HDMI or tuner input to switch. `source_panel_service` and `source_panel_action`
open the settings app's "信号源" page (`com.dangbei.tv.settings.INPUTSOURCE_SETTINGS`); on this box
that page is display-only and its rows cannot be selected. Switching inputs happens on the TV or
projector the box is plugged into.

## Known issues

- `com.dangbei.dbdownloadrefs` must stay enabled: disabling it makes system_server throw a
  NullPointerException right after HOME and restart the framework.

## Undo

```bash
tools/restore.sh examples/dangbei-dbb3/debloat.txt com.dangbei.leard.leradlauncher
tools/tv.py 'content delete --uri content://com.dangbei.dangbeiref.data/process_protect_list_info --where "appPackageName='"'"'com.gathin.tvhome'"'"'"'
tools/theme.sh --reset
```

Tested in October 2026.
