package com.gathin.tvhome;

/** The TV's own screensaver that Home opens after sitting idle (config.xml, home_idle_screensaver_*). */
final class IdleScreensaver {
    private IdleScreensaver() { }

    /** Delay in ms before Home opens it, or 0 when off: no action, or no minutes. */
    static long delayMs(int minutes, String action) {
        return minutes > 0 && action != null && !action.trim().isEmpty() ? minutes * 60_000L : 0L;
    }
}
