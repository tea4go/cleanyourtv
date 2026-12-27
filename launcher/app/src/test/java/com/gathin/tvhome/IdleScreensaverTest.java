package com.gathin.tvhome;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class IdleScreensaverTest {
    private static final String ACTION = "com.xiaomi.mico.screensaver.lock";

    @Test public void offWhenNoAction() {
        assertEquals(0, IdleScreensaver.delayMs(5, ""));
        assertEquals(0, IdleScreensaver.delayMs(5, "   "));
        assertEquals(0, IdleScreensaver.delayMs(5, null));
    }

    @Test public void offWhenNoMinutes() {
        assertEquals(0, IdleScreensaver.delayMs(0, ACTION));
        assertEquals(0, IdleScreensaver.delayMs(-1, ACTION));
    }

    @Test public void delayIsInMinutes() {
        assertEquals(60_000L, IdleScreensaver.delayMs(1, ACTION));
        assertEquals(600_000L, IdleScreensaver.delayMs(10, " " + ACTION + " "));
    }
}
