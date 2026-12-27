package com.gathin.tvhome;

/**
 * The bottom-edge swipe up on the Redmi touch screen speaker (X08C). MiSystemUI's gesture layer sends the
 * protected broadcast {@link #ACTION} with the "KEY_OPERATION" extra "home"; the stock MicoLauncher answered it
 * until it was disabled, so Home answers it instead while mico_gesture_home is on.
 */
final class MicoGesture {
    static final String ACTION = "com.xiaomi.lx04.SYSTEM_UI_OPERATION";
    static final String EXTRA_OPERATION = "KEY_OPERATION";

    /** True for the broadcast's home operation (a bottom swipe up); MiSystemUI's other operations are ignored. */
    static boolean isHome(String action, String operation) {
        return ACTION.equals(action) && "home".equals(operation);
    }

    private MicoGesture() {
    }
}
