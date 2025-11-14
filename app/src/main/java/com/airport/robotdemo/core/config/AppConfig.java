package com.airport.robotdemo.core.config;

import android.content.Context;
import android.content.SharedPreferences;

import com.airport.robotdemo.core.constants.AppConstants;
import com.airport.robotdemo.core.constants.RobotConstants;

/**
 * Application Configuration Manager
 * Singleton class quản lý tất cả settings của ứng dụng
 *
 * <p>Chức năng:
 * - Lưu/load settings từ SharedPreferences
 * - Quản lý Mock/Real mode
 * - Quản lý thông tin Robot (IP, Port, Keys)
 * - Quản lý feature flags (ASR, Face, SLAM)
 * - Quản lý ngôn ngữ
 * </p>
 *
 * <p>Usage:
 * <pre>
 * AppConfig config = AppConfig.getInstance();
 * config.init(context);
 * boolean useMock = config.isUseMockRobot();
 * </pre>
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public class AppConfig {

    private static final String TAG = "AppConfig";

    // Singleton instance
    private static AppConfig instance;
    private static final Object LOCK = new Object();

    // SharedPreferences
    private SharedPreferences preferences;

    // Configuration fields
    private boolean useMockRobot;
    private boolean enableDebugLog;
    private String robotIp;
    private int robotPort;
    private String apiKey;
    private String userKey;
    private String currentLanguage;
    private boolean enableAsr;
    private boolean enableFace;
    private boolean enableSlam;
    private boolean isFirstRun;

    /**
     * Private constructor (Singleton pattern)
     */
    private AppConfig() {
        // Default values
        this.useMockRobot = true;  // Mặc định dùng Mock để test
        this.enableDebugLog = true;
        this.robotIp = RobotConstants.DEFAULT_ROBOT_IP;
        this.robotPort = RobotConstants.DEFAULT_ROBOT_PORT;
        this.apiKey = "";
        this.userKey = "";
        this.currentLanguage = AppConstants.LANG_ENGLISH;
        this.enableAsr = true;
        this.enableFace = true;
        this.enableSlam = true;
        this.isFirstRun = true;
    }

    /**
     * Get singleton instance (Thread-safe)
     *
     * @return AppConfig instance
     */
    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (LOCK) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    /**
     * Initialize configuration with Context
     * Load saved settings from SharedPreferences
     *
     * @param context Application context
     */
    public void init(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }

        preferences = context.getSharedPreferences(
            AppConstants.PREF_NAME,
            Context.MODE_PRIVATE
        );

        loadFromPreferences();
    }

    /**
     * Load settings from SharedPreferences
     */
    public void loadFromPreferences() {
        if (preferences == null) {
            return;
        }

        useMockRobot = preferences.getBoolean(AppConstants.PREF_USE_MOCK, true);
        enableDebugLog = preferences.getBoolean(AppConstants.PREF_DEBUG_LOG, true);
        robotIp = preferences.getString(AppConstants.PREF_ROBOT_IP, RobotConstants.DEFAULT_ROBOT_IP);
        robotPort = preferences.getInt(AppConstants.PREF_ROBOT_PORT, RobotConstants.DEFAULT_ROBOT_PORT);
        apiKey = preferences.getString(AppConstants.PREF_API_KEY, "");
        userKey = preferences.getString(AppConstants.PREF_USER_KEY, "");
        currentLanguage = preferences.getString(AppConstants.PREF_LANGUAGE, AppConstants.LANG_ENGLISH);
        isFirstRun = preferences.getBoolean(AppConstants.PREF_FIRST_RUN, true);
    }

    /**
     * Save all settings to SharedPreferences
     */
    public void saveToPreferences() {
        if (preferences == null) {
            return;
        }

        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean(AppConstants.PREF_USE_MOCK, useMockRobot);
        editor.putBoolean(AppConstants.PREF_DEBUG_LOG, enableDebugLog);
        editor.putString(AppConstants.PREF_ROBOT_IP, robotIp);
        editor.putInt(AppConstants.PREF_ROBOT_PORT, robotPort);
        editor.putString(AppConstants.PREF_API_KEY, apiKey);
        editor.putString(AppConstants.PREF_USER_KEY, userKey);
        editor.putString(AppConstants.PREF_LANGUAGE, currentLanguage);
        editor.putBoolean(AppConstants.PREF_FIRST_RUN, isFirstRun);
        editor.apply();
    }

    // ═══════════════════════════════════════════════════════
    // GETTERS
    // ═══════════════════════════════════════════════════════

    public boolean isUseMockRobot() {
        return useMockRobot;
    }

    public boolean isEnableDebugLog() {
        return enableDebugLog;
    }

    public String getRobotIp() {
        return robotIp;
    }

    public int getRobotPort() {
        return robotPort;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getUserKey() {
        return userKey;
    }

    public String getCurrentLanguage() {
        return currentLanguage;
    }

    public boolean isEnableAsr() {
        return enableAsr;
    }

    public boolean isEnableFace() {
        return enableFace;
    }

    public boolean isEnableSlam() {
        return enableSlam;
    }

    public boolean isFirstRun() {
        return isFirstRun;
    }

    // ═══════════════════════════════════════════════════════
    // SETTERS
    // ═══════════════════════════════════════════════════════

    public void setUseMockRobot(boolean useMockRobot) {
        this.useMockRobot = useMockRobot;
        saveToPreferences();
    }

    public void setEnableDebugLog(boolean enableDebugLog) {
        this.enableDebugLog = enableDebugLog;
        saveToPreferences();
    }

    public void setRobotIp(String robotIp) {
        this.robotIp = robotIp;
        saveToPreferences();
    }

    public void setRobotPort(int robotPort) {
        this.robotPort = robotPort;
        saveToPreferences();
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
        saveToPreferences();
    }

    public void setUserKey(String userKey) {
        this.userKey = userKey;
        saveToPreferences();
    }

    public void setCurrentLanguage(String currentLanguage) {
        this.currentLanguage = currentLanguage;
        saveToPreferences();
    }

    public void setEnableAsr(boolean enableAsr) {
        this.enableAsr = enableAsr;
    }

    public void setEnableFace(boolean enableFace) {
        this.enableFace = enableFace;
    }

    public void setEnableSlam(boolean enableSlam) {
        this.enableSlam = enableSlam;
    }

    public void setFirstRun(boolean firstRun) {
        this.isFirstRun = firstRun;
        saveToPreferences();
    }

    // ═══════════════════════════════════════════════════════
    // UTILITY METHODS
    // ═══════════════════════════════════════════════════════

    /**
     * Reset all settings to default
     */
    public void resetToDefault() {
        this.useMockRobot = true;
        this.enableDebugLog = true;
        this.robotIp = RobotConstants.DEFAULT_ROBOT_IP;
        this.robotPort = RobotConstants.DEFAULT_ROBOT_PORT;
        this.apiKey = "";
        this.userKey = "";
        this.currentLanguage = AppConstants.LANG_ENGLISH;
        this.enableAsr = true;
        this.enableFace = true;
        this.enableSlam = true;
        saveToPreferences();
    }

    /**
     * Get full robot address (IP:Port)
     *
     * @return Robot address string
     */
    public String getRobotAddress() {
        return robotIp + ":" + robotPort;
    }

    /**
     * Check if API credentials are configured
     *
     * @return true if both API key and User key are not empty
     */
    public boolean hasApiCredentials() {
        return apiKey != null && !apiKey.isEmpty()
            && userKey != null && !userKey.isEmpty();
    }

    @Override
    public String toString() {
        return "AppConfig{" +
                "useMockRobot=" + useMockRobot +
                ", enableDebugLog=" + enableDebugLog +
                ", robotIp='" + robotIp + '\'' +
                ", robotPort=" + robotPort +
                ", currentLanguage='" + currentLanguage + '\'' +
                ", enableAsr=" + enableAsr +
                ", enableFace=" + enableFace +
                ", enableSlam=" + enableSlam +
                '}';
    }
}

