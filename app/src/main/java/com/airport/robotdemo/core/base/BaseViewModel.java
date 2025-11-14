package com.airport.robotdemo.core.base;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.airport.robotdemo.core.utils.Logger;

/**
 * Base ViewModel
 * Tất cả ViewModel trong app phải extend class này
 *
 * <p>Chức năng:
 * - Quản lý loading state
 * - Quản lý error messages
 * - Quản lý success messages
 * - Logging helpers
 * - Lifecycle aware
 * </p>
 *
 * <p>Usage:
 * <pre>
 * public class MainViewModel extends BaseViewModel {
 *     public void loadData() {
 *         setLoading(true);
 *         // Load data...
 *         setLoading(false);
 *     }
 * }
 * </pre>
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public abstract class BaseViewModel extends ViewModel {

    /**
     * TAG cho logging (tự động = tên class)
     */
    protected final String TAG;

    /**
     * LiveData cho loading state
     */
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    /**
     * LiveData cho error messages
     */
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    /**
     * LiveData cho success messages
     */
    private final MutableLiveData<String> successMessage = new MutableLiveData<>();

    /**
     * LiveData cho info messages
     */
    private final MutableLiveData<String> infoMessage = new MutableLiveData<>();

    /**
     * Constructor
     */
    public BaseViewModel() {
        TAG = this.getClass().getSimpleName();
        logDebug("ViewModel created");

        // Set default loading state
        isLoading.setValue(false);
    }

    // ═══════════════════════════════════════════════════════
    // LIVEDATA GETTERS (Expose as LiveData, not MutableLiveData)
    // ═══════════════════════════════════════════════════════

    /**
     * Get loading state LiveData
     *
     * @return LiveData<Boolean>
     */
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    /**
     * Get error message LiveData
     *
     * @return LiveData<String>
     */
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    /**
     * Get success message LiveData
     *
     * @return LiveData<String>
     */
    public LiveData<String> getSuccessMessage() {
        return successMessage;
    }

    /**
     * Get info message LiveData
     *
     * @return LiveData<String>
     */
    public LiveData<String> getInfoMessage() {
        return infoMessage;
    }

    // ═══════════════════════════════════════════════════════
    // STATE MANAGEMENT
    // ═══════════════════════════════════════════════════════

    /**
     * Set loading state
     *
     * @param loading true if loading
     */
    protected void setLoading(boolean loading) {
        isLoading.postValue(loading);
        logDebug("Loading: " + loading);
    }

    /**
     * Set error message
     *
     * @param message Error message
     */
    protected void setError(String message) {
        errorMessage.postValue(message);
        logError(message);
    }

    /**
     * Set success message
     *
     * @param message Success message
     */
    protected void setSuccess(String message) {
        successMessage.postValue(message);
        logSuccess(message);
    }

    /**
     * Set info message
     *
     * @param message Info message
     */
    protected void setInfo(String message) {
        infoMessage.postValue(message);
        logInfo(message);
    }

    /**
     * Clear all messages
     */
    protected void clearMessages() {
        errorMessage.postValue(null);
        successMessage.postValue(null);
        infoMessage.postValue(null);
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

    // ═══════════════════════════════════════════════════════
    // LIFECYCLE
    // ═══════════════════════════════════════════════════════

    @Override
    protected void onCleared() {
        super.onCleared();
        logDebug("ViewModel cleared");
    }
}

