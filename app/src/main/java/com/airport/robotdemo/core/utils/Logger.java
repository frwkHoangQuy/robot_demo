package com.airport.robotdemo.core.utils;

import android.util.Log;

import com.airport.robotdemo.core.config.AppConfig;
import com.airport.robotdemo.core.constants.LogConstants;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Custom Logger for Airport Robot Demo
 * Cung cấp logging với nhiều levels và colors
 *
 * <p>Features:
 * - 5 log levels: DEBUG, INFO, WARNING, ERROR, SUCCESS
 * - Color-coded console output
 * - Timestamp formatting
 * - Check debug mode trước khi log
 * - JSON formatting support
 * </p>
 *
 * <p>Usage:
 * <pre>
 * Logger.d(TAG, "Debug message");
 * Logger.i(TAG, "Info message");
 * Logger.w(TAG, "Warning message");
 * Logger.e(TAG, "Error message");
 * Logger.success(TAG, "Success message");
 * Logger.json(TAG, jsonString);
 * </pre>
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public class Logger {

    private static final SimpleDateFormat TIME_FORMAT =
        new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault());

    /**
     * Check if logging is enabled
     *
     * @return true if debug log is enabled in AppConfig
     */
    private static boolean isLoggingEnabled() {
        return AppConfig.getInstance().isEnableDebugLog();
    }

    /**
     * Format log message with timestamp and level
     *
     * @param tag Log tag
     * @param level Log level
     * @param message Message
     * @return Formatted message
     */
    private static String formatMessage(String tag, String level, String message) {
        String timestamp = TIME_FORMAT.format(new Date());
        return String.format(LogConstants.LOG_FORMAT, tag, level, timestamp, message);
    }

    // ═══════════════════════════════════════════════════════
    // DEBUG LEVEL
    // ═══════════════════════════════════════════════════════

    /**
     * Log DEBUG message
     *
     * @param tag Log tag
     * @param message Message to log
     */
    public static void d(String tag, String message) {
        if (!isLoggingEnabled()) return;

        String formatted = formatMessage(tag, LogConstants.LEVEL_DEBUG, message);
        Log.d(tag, LogConstants.COLOR_DEBUG + formatted + LogConstants.COLOR_RESET);
    }

    /**
     * Log DEBUG message with formatted args
     *
     * @param tag Log tag
     * @param format Format string
     * @param args Arguments
     */
    public static void d(String tag, String format, Object... args) {
        if (!isLoggingEnabled()) return;

        String message = String.format(Locale.getDefault(), format, args);
        d(tag, message);
    }

    // ═══════════════════════════════════════════════════════
    // INFO LEVEL
    // ═══════════════════════════════════════════════════════

    /**
     * Log INFO message
     *
     * @param tag Log tag
     * @param message Message to log
     */
    public static void i(String tag, String message) {
        if (!isLoggingEnabled()) return;

        String formatted = formatMessage(tag, LogConstants.LEVEL_INFO, message);
        Log.i(tag, LogConstants.COLOR_INFO + formatted + LogConstants.COLOR_RESET);
    }

    /**
     * Log INFO message with formatted args
     *
     * @param tag Log tag
     * @param format Format string
     * @param args Arguments
     */
    public static void i(String tag, String format, Object... args) {
        if (!isLoggingEnabled()) return;

        String message = String.format(Locale.getDefault(), format, args);
        i(tag, message);
    }

    // ═══════════════════════════════════════════════════════
    // WARNING LEVEL
    // ═══════════════════════════════════════════════════════

    /**
     * Log WARNING message
     *
     * @param tag Log tag
     * @param message Message to log
     */
    public static void w(String tag, String message) {
        if (!isLoggingEnabled()) return;

        String formatted = formatMessage(tag, LogConstants.LEVEL_WARNING, message);
        Log.w(tag, LogConstants.COLOR_WARNING + formatted + LogConstants.COLOR_RESET);
    }

    /**
     * Log WARNING message with formatted args
     *
     * @param tag Log tag
     * @param format Format string
     * @param args Arguments
     */
    public static void w(String tag, String format, Object... args) {
        if (!isLoggingEnabled()) return;

        String message = String.format(Locale.getDefault(), format, args);
        w(tag, message);
    }

    // ═══════════════════════════════════════════════════════
    // ERROR LEVEL
    // ═══════════════════════════════════════════════════════

    /**
     * Log ERROR message
     *
     * @param tag Log tag
     * @param message Message to log
     */
    public static void e(String tag, String message) {
        // Error luôn log, bất kể debug mode
        String formatted = formatMessage(tag, LogConstants.LEVEL_ERROR, message);
        Log.e(tag, LogConstants.COLOR_ERROR + formatted + LogConstants.COLOR_RESET);
    }

    /**
     * Log ERROR message with exception
     *
     * @param tag Log tag
     * @param message Message to log
     * @param throwable Exception
     */
    public static void e(String tag, String message, Throwable throwable) {
        String formatted = formatMessage(tag, LogConstants.LEVEL_ERROR, message);
        Log.e(tag, LogConstants.COLOR_ERROR + formatted + LogConstants.COLOR_RESET, throwable);
    }

    /**
     * Log ERROR message with formatted args
     *
     * @param tag Log tag
     * @param format Format string
     * @param args Arguments
     */
    public static void e(String tag, String format, Object... args) {
        String message = String.format(Locale.getDefault(), format, args);
        e(tag, message);
    }

    // ═══════════════════════════════════════════════════════
    // SUCCESS LEVEL
    // ═══════════════════════════════════════════════════════

    /**
     * Log SUCCESS message
     * Custom level để highlight successful operations
     *
     * @param tag Log tag
     * @param message Message to log
     */
    public static void success(String tag, String message) {
        if (!isLoggingEnabled()) return;

        String formatted = formatMessage(tag, LogConstants.LEVEL_SUCCESS, message);
        Log.i(tag, LogConstants.COLOR_SUCCESS + formatted + LogConstants.COLOR_RESET);
    }

    /**
     * Log SUCCESS message with formatted args
     *
     * @param tag Log tag
     * @param format Format string
     * @param args Arguments
     */
    public static void success(String tag, String format, Object... args) {
        if (!isLoggingEnabled()) return;

        String message = String.format(Locale.getDefault(), format, args);
        success(tag, message);
    }

    // ═══════════════════════════════════════════════════════
    // SPECIAL METHODS
    // ═══════════════════════════════════════════════════════

    /**
     * Log JSON với formatting đẹp
     *
     * @param tag Log tag
     * @param json JSON string
     */
    public static void json(String tag, String json) {
        if (!isLoggingEnabled()) return;

        if (json == null || json.isEmpty()) {
            d(tag, "Empty JSON");
            return;
        }

        try {
            // Pretty print JSON (simplified version)
            String formatted = json.replace(",", ",\n  ")
                                  .replace("{", "{\n  ")
                                  .replace("}", "\n}");
            d(tag, "JSON:\n" + formatted);
        } catch (Exception e) {
            e(tag, "Failed to format JSON: " + e.getMessage());
            d(tag, "Raw JSON: " + json);
        }
    }

    /**
     * Log separator line (dùng để ngăn cách các phần log)
     *
     * @param tag Log tag
     */
    public static void separator(String tag) {
        if (!isLoggingEnabled()) return;

        d(tag, "════════════════════════════════════════════════════════");
    }

    /**
     * Private constructor để prevent instantiation
     */
    private Logger() {
        throw new AssertionError("Cannot instantiate Logger class");
    }
}

