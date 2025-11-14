package com.airport.robotdemo.core.utils;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

/**
 * View Utilities
 * Các helper methods cho UI operations
 *
 * <p>Features:
 * - Toast helpers (short/long)
 * - Keyboard show/hide
 * - View visibility helpers
 * - DP/PX conversion
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public class ViewUtils {

    // ═══════════════════════════════════════════════════════
    // TOAST HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Show short Toast message
     *
     * @param context Context
     * @param message Message to show
     */
    public static void showToast(Context context, String message) {
        if (context != null && message != null) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Show long Toast message
     *
     * @param context Context
     * @param message Message to show
     */
    public static void showLongToast(Context context, String message) {
        if (context != null && message != null) {
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Show Toast from resource string
     *
     * @param context Context
     * @param resId String resource ID
     */
    public static void showToast(Context context, int resId) {
        if (context != null) {
            Toast.makeText(context, resId, Toast.LENGTH_SHORT).show();
        }
    }

    // ═══════════════════════════════════════════════════════
    // KEYBOARD HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Hide soft keyboard
     *
     * @param context Context
     * @param view Current focused view
     */
    public static void hideKeyboard(Context context, View view) {
        if (context != null && view != null) {
            InputMethodManager imm = (InputMethodManager)
                context.getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    /**
     * Show soft keyboard
     *
     * @param context Context
     * @param view View to focus
     */
    public static void showKeyboard(Context context, View view) {
        if (context != null && view != null) {
            view.requestFocus();
            InputMethodManager imm = (InputMethodManager)
                context.getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
            }
        }
    }

    // ═══════════════════════════════════════════════════════
    // VISIBILITY HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Set view visible
     *
     * @param view View to show
     */
    public static void setVisible(View view) {
        if (view != null) {
            view.setVisibility(View.VISIBLE);
        }
    }

    /**
     * Set view invisible (still takes up space)
     *
     * @param view View to hide
     */
    public static void setInvisible(View view) {
        if (view != null) {
            view.setVisibility(View.INVISIBLE);
        }
    }

    /**
     * Set view gone (doesn't take up space)
     *
     * @param view View to hide
     */
    public static void setGone(View view) {
        if (view != null) {
            view.setVisibility(View.GONE);
        }
    }

    /**
     * Toggle view visibility
     *
     * @param view View to toggle
     */
    public static void toggleVisibility(View view) {
        if (view != null) {
            view.setVisibility(view.getVisibility() == View.VISIBLE
                ? View.GONE : View.VISIBLE);
        }
    }

    // ═══════════════════════════════════════════════════════
    // DIMENSION HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Convert DP to Pixels
     *
     * @param context Context
     * @param dp DP value
     * @return Pixel value
     */
    public static int dpToPx(Context context, float dp) {
        if (context == null) return 0;

        float density = context.getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    /**
     * Convert Pixels to DP
     *
     * @param context Context
     * @param px Pixel value
     * @return DP value
     */
    public static int pxToDp(Context context, float px) {
        if (context == null) return 0;

        float density = context.getResources().getDisplayMetrics().density;
        return Math.round(px / density);
    }

    /**
     * Private constructor để prevent instantiation
     */
    private ViewUtils() {
        throw new AssertionError("Cannot instantiate ViewUtils class");
    }
}

