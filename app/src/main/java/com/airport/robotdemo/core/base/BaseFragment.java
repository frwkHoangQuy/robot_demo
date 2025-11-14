package com.airport.robotdemo.core.base;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.View;

import com.airport.robotdemo.core.config.AppConfig;
import com.airport.robotdemo.core.utils.Logger;
import com.airport.robotdemo.core.utils.ViewUtils;

/**
 * Base Fragment
 * Tất cả Fragment trong app phải extend class này
 *
 * <p>Chức năng:
 * - Logging tự động với TAG = tên class
 * - Access to BaseActivity helpers
 * - Toast/Error message helpers
 * - Lifecycle logging
 * - AppConfig access
 * </p>
 *
 * <p>Usage:
 * <pre>
 * public class HomeFragment extends BaseFragment {
 *     public View onCreateView(...) {
 *         View view = inflater.inflate(R.layout.fragment_home, container, false);
 *         return view;
 *     }
 * }
 * </pre>
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public abstract class BaseFragment extends Fragment {

    /**
     * TAG tự động = tên class
     */
    protected String TAG;

    /**
     * Reference to BaseActivity
     */
    protected BaseActivity baseActivity;

    /**
     * AppConfig instance
     */
    protected AppConfig appConfig;

    // ═══════════════════════════════════════════════════════
    // LIFECYCLE METHODS
    // ═══════════════════════════════════════════════════════

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        // Set TAG
        TAG = this.getClass().getSimpleName();

        // Get BaseActivity reference
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        }

        // Get AppConfig
        appConfig = AppConfig.getInstance();

        logDebug("onAttach()");
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        logDebug("onCreate()");
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        logDebug("onViewCreated()");
    }

    @Override
    public void onStart() {
        super.onStart();
        logDebug("onStart()");
    }

    @Override
    public void onResume() {
        super.onResume();
        logDebug("onResume()");
    }

    @Override
    public void onPause() {
        super.onPause();
        logDebug("onPause()");
    }

    @Override
    public void onStop() {
        super.onStop();
        logDebug("onStop()");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        logDebug("onDestroyView()");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        logDebug("onDestroy()");
    }

    @Override
    public void onDetach() {
        super.onDetach();
        logDebug("onDetach()");
        baseActivity = null;
    }

    // ═══════════════════════════════════════════════════════
    // BASEACTIVITY HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Get BaseActivity instance
     *
     * @return BaseActivity or null
     */
    protected BaseActivity getBaseActivity() {
        return baseActivity;
    }

    /**
     * Show loading dialog via BaseActivity
     */
    protected void showLoading() {
        if (baseActivity != null) {
            baseActivity.showLoading();
        }
    }

    /**
     * Show loading with message
     *
     * @param message Loading message
     */
    protected void showLoading(String message) {
        if (baseActivity != null) {
            baseActivity.showLoading(message);
        }
    }

    /**
     * Hide loading dialog
     */
    protected void hideLoading() {
        if (baseActivity != null) {
            baseActivity.hideLoading();
        }
    }

    // ═══════════════════════════════════════════════════════
    // TOAST & MESSAGE HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Show short toast
     *
     * @param message Message to show
     */
    protected void showToast(String message) {
        if (getContext() != null) {
            ViewUtils.showToast(getContext(), message);
        }
    }

    /**
     * Show long toast
     *
     * @param message Message to show
     */
    protected void showLongToast(String message) {
        if (getContext() != null) {
            ViewUtils.showLongToast(getContext(), message);
        }
    }

    /**
     * Show toast from resource
     *
     * @param resId String resource ID
     */
    protected void showToast(int resId) {
        if (getContext() != null) {
            ViewUtils.showToast(getContext(), resId);
        }
    }

    /**
     * Show error message
     *
     * @param message Error message
     */
    protected void showError(String message) {
        if (baseActivity != null) {
            baseActivity.showError(message);
        }
    }

    /**
     * Show error with title
     *
     * @param title Error title
     * @param message Error message
     */
    protected void showError(String title, String message) {
        if (baseActivity != null) {
            baseActivity.showError(title, message);
        }
    }

    /**
     * Show info dialog
     *
     * @param title Dialog title
     * @param message Message
     */
    protected void showInfo(String title, String message) {
        if (baseActivity != null) {
            baseActivity.showInfo(title, message);
        }
    }

    // ═══════════════════════════════════════════════════════
    // LOGGING HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Log debug message
     *
     * @param message Message to log
     */
    protected void logDebug(String message) {
        Logger.d(TAG, message);
    }

    /**
     * Log info message
     *
     * @param message Message to log
     */
    protected void logInfo(String message) {
        Logger.i(TAG, message);
    }

    /**
     * Log warning message
     *
     * @param message Message to log
     */
    protected void logWarning(String message) {
        Logger.w(TAG, message);
    }

    /**
     * Log error message
     *
     * @param message Message to log
     */
    protected void logError(String message) {
        Logger.e(TAG, message);
    }

    /**
     * Log error with exception
     *
     * @param message Message to log
     * @param throwable Exception
     */
    protected void logError(String message, Throwable throwable) {
        Logger.e(TAG, message, throwable);
    }

    /**
     * Log success message
     *
     * @param message Message to log
     */
    protected void logSuccess(String message) {
        Logger.success(TAG, message);
    }
}

