package com.gathin.tvhome;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MicoGestureTest {
    @Test public void homeOperationMatches() {
        assertTrue(MicoGesture.isHome("com.xiaomi.lx04.SYSTEM_UI_OPERATION", "home"));
    }

    @Test public void otherOperationsAndActionsAreIgnored() {
        assertFalse(MicoGesture.isHome("com.xiaomi.lx04.SYSTEM_UI_OPERATION", "setting"));
        assertFalse(MicoGesture.isHome("com.xiaomi.lx04.SYSTEM_UI_OPERATION", "music"));
        assertFalse(MicoGesture.isHome("com.xiaomi.lx04.SYSTEM_UI_OPERATION", null));
        assertFalse(MicoGesture.isHome("com.example.OTHER", "home"));
        assertFalse(MicoGesture.isHome(null, "home"));
    }
}
