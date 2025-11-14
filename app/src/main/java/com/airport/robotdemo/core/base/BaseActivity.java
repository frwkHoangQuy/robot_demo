package com.airport.robotdemo.core.base;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.airport.robotdemo.core.config.AppConfig;
import com.airport.robotdemo.core.utils.Logger;
import com.airport.robotdemo.core.utils.ViewUtils;


/**
 * Base Activity
 * Tất cả Activity trong app phải extend class này
 *
 * <p>Chức năng:
 * - Quản lý loading dialog
 * - Toast/Error message helpers
 * - Navigation helpers
 * - Logging helpers tự động với TAG
 * - Toolbar setup helpers
 * - Permission helpers
 * - Access to AppConfig
 * </p>
 *
 * <p>Usage:
 * <pre>
 * public class MainActivity extends BaseActivity {
 *     protected void onCreate(Bundle savedInstanceState) {
 *         super.onCreate(savedInstanceState);
 *         setContentView(R.layout.activity_main);
 *     }
 * }
 * </pre>
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public abstract class BaseActivity extends AppCompatActivity {

    /**
     * TAG tự động = tên class
     */
    protected String TAG;

    /**
     * Loading dialog
     */
    private ProgressDialog loadingDialog;

    /**
     * AppConfig instance
     */
    protected AppConfig appConfig;

    // ═══════════════════════════════════════════════════════
    // LIFECYCLE METHODS
    // ═══════════════════════════════════════════════════════

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set TAG = class name
        TAG = this.getClass().getSimpleName();

        // Get AppConfig instance
        appConfig = AppConfig.getInstance();

        logDebug("onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        logDebug("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        logDebug("onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        logDebug("onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        logDebug("onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Dismiss loading dialog
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
            loadingDialog = null;
        }

        logDebug("onDestroy()");
    }

    // ═══════════════════════════════════════════════════════
    // LOADING DIALOG
    // ═══════════════════════════════════════════════════════

    /**
     * Show loading dialog with default message
     */
    protected void showLoading() {
        showLoading("Loading...");
    }

    /**
     * Show loading dialog with custom message
     *
     * @param message Loading message
     */
    protected void showLoading(String message) {
        if (isFinishing()) return;

        if (loadingDialog == null) {
            loadingDialog = new ProgressDialog(this);
            loadingDialog.setCancelable(false);
        }

        loadingDialog.setMessage(message);

        if (!loadingDialog.isShowing()) {
            loadingDialog.show();
        }
    }

    /**
     * Hide loading dialog
     */
    protected void hideLoading() {
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
        }
    }

    /**
     * Check if loading dialog is showing
     *
     * @return true if showing
     */
    protected boolean isLoading() {
        return loadingDialog != null && loadingDialog.isShowing();
    }

    // ═══════════════════════════════════════════════════════
    // TOAST & MESSAGE HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Show short toast message
     *
     * @param message Message to show
     */
    protected void showToast(String message) {
        ViewUtils.showToast(this, message);
    }

    /**
     * Show long toast message
     *
     * @param message Message to show
     */
    protected void showLongToast(String message) {
        ViewUtils.showLongToast(this, message);
    }

    /**
     * Show toast from string resource
     *
     * @param resId String resource ID
     */
    protected void showToast(int resId) {
        ViewUtils.showToast(this, resId);
    }

    /**
     * Show error message in AlertDialog
     *
     * @param message Error message
     */
    protected void showError(String message) {
        if (isFinishing()) return;

        new AlertDialog.Builder(this)
            .setTitle("Error")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show();

        logError(message);
    }

    /**
     * Show error message in AlertDialog with title
     *
     * @param title Dialog title
     * @param message Error message
     */
    protected void showError(String title, String message) {
        if (isFinishing()) return;

        new AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show();

        logError(title + ": " + message);
    }

    /**
     * Show info dialog
     *
     * @param title Dialog title
     * @param message Message
     */
    protected void showInfo(String title, String message) {
        if (isFinishing()) return;

        new AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show();
    }

    /**
     * Show confirmation dialog
     *
     * @param title Dialog title
     * @param message Message
     * @param positiveListener Listener for positive button
     */
    protected void showConfirmation(String title, String message,
                                    final Runnable positiveListener) {
        if (isFinishing()) return;

        new AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Yes", (dialog, which) -> {
                if (positiveListener != null) {
                    positiveListener.run();
                }
            })
            .setNegativeButton("No", null)
            .show();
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
     * Log error message with exception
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

    // ═══════════════════════════════════════════════════════
    // NAVIGATION HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Navigate to another activity
     *
     * @param activityClass Target activity class
     */
    protected void navigateTo(Class<?> activityClass) {
        Intent intent = new Intent(this, activityClass);
        startActivity(intent);
    }

    /**
     * Navigate to another activity with extras
     *
     * @param activityClass Target activity class
     * @param extras Bundle extras
     */
    protected void navigateTo(Class<?> activityClass, Bundle extras) {
        Intent intent = new Intent(this, activityClass);
        if (extras != null) {
            intent.putExtras(extras);
        }
        startActivity(intent);
    }

    /**
     * Navigate to another activity and finish current
     *
     * @param activityClass Target activity class
     */
    protected void navigateToAndFinish(Class<?> activityClass) {
        navigateTo(activityClass);
        finish();
    }

    /**
     * Navigate to another activity for result
     *
     * @param activityClass Target activity class
     * @param requestCode Request code
     */
    protected void navigateForResult(Class<?> activityClass, int requestCode) {
        Intent intent = new Intent(this, activityClass);
        startActivityForResult(intent, requestCode);
    }

    // ═══════════════════════════════════════════════════════
    // TOOLBAR HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Setup toolbar with title
     *
     * @param toolbar Toolbar widget
     * @param title Title text
     */
    protected void setupToolbar(Toolbar toolbar, String title) {
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(title);
            }
        }
    }

    /**
     * Setup toolbar with title and back button
     *
     * @param toolbar Toolbar widget
     * @param title Title text
     */
    protected void setupToolbarWithBack(Toolbar toolbar, String title) {
        setupToolbar(toolbar, title);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }

    /**
     * Enable/disable toolbar back button
     *
     * @param enable true to enable
     */
    protected void setToolbarBackEnabled(boolean enable) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(enable);
            getSupportActionBar().setDisplayShowHomeEnabled(enable);
        }
    }

    // ═══════════════════════════════════════════════════════
    // PERMISSION HELPERS
    // ═══════════════════════════════════════════════════════

    /**
     * Check if has permission
     *
     * @param permission Permission to check
     * @return true if granted
     */
    protected boolean hasPermission(String permission) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            return checkSelfPermission(permission) ==
                   android.content.pm.PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    /**
     * Request permission
     *
     * @param permission Permission to request
     * @param requestCode Request code
     */
    protected void requestPermission(String permission, int requestCode) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            requestPermissions(new String[]{permission}, requestCode);
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode,
                                          @NonNull String[] permissions,
                                          @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        // Log permission result
        for (int i = 0; i < permissions.length; i++) {
            boolean granted = grantResults[i] ==
                             android.content.pm.PackageManager.PERMISSION_GRANTED;
            logInfo("Permission " + permissions[i] + ": " +
                   (granted ? "GRANTED" : "DENIED"));
        }
    }
}

