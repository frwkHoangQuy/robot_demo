package com.airport.robotdemo.core.constants;

/**
 * Logging system constants
 * Định nghĩa các hằng số cho hệ thống logging
 *
 * <p>Class này định nghĩa các constant cho:
 * - Log levels (DEBUG, INFO, WARNING, ERROR, SUCCESS)
 * - Log tags cho từng module
 * - Log file settings
 * - Log colors (ANSI codes)
 * - Log format
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public class LogConstants {

    // ═══════════════════════════════════════════════════════
    // LOG LEVELS
    // ═══════════════════════════════════════════════════════

    /** Level: Debug - Thông tin debug chi tiết */
    public static final String LEVEL_DEBUG = "DEBUG";

    /** Level: Info - Thông tin thông thường */
    public static final String LEVEL_INFO = "INFO";

    /** Level: Warning - Cảnh báo */
    public static final String LEVEL_WARNING = "WARNING";

    /** Level: Error - Lỗi */
    public static final String LEVEL_ERROR = "ERROR";

    /** Level: Success - Thành công */
    public static final String LEVEL_SUCCESS = "SUCCESS";

    // ═══════════════════════════════════════════════════════
    // LOG TAGS (Theo module)
    // ═══════════════════════════════════════════════════════

    /** Tag: App chung */
    public static final String TAG_APP = "AirportRobot";

    /** Tag: Robot operations */
    public static final String TAG_ROBOT = "Robot";

    /** Tag: Voice/Speech */
    public static final String TAG_VOICE = "Voice";

    /** Tag: Navigation/SLAM */
    public static final String TAG_NAVIGATION = "Navigation";

    /** Tag: Face Recognition */
    public static final String TAG_FACE = "Face";

    /** Tag: Network/API */
    public static final String TAG_NETWORK = "Network";

    /** Tag: Database */
    public static final String TAG_DATABASE = "Database";

    /** Tag: UI/Activity */
    public static final String TAG_UI = "UI";

    /** Tag: Sensors */
    public static final String TAG_SENSOR = "Sensor";

    /** Tag: Battery */
    public static final String TAG_BATTERY = "Battery";

    /** Tag: Configuration */
    public static final String TAG_CONFIG = "Config";

    /** Tag: Permission */
    public static final String TAG_PERMISSION = "Permission";

    // ═══════════════════════════════════════════════════════
    // LOG FILE SETTINGS
    // ═══════════════════════════════════════════════════════

    /** Prefix cho file log */
    public static final String LOG_FILE_PREFIX = "robot_log_";

    /** Extension file log */
    public static final String LOG_FILE_EXTENSION = ".txt";

    /** Tên folder chứa logs */
    public static final String LOG_FOLDER_NAME = "AirportRobotLogs";

    /** Kích thước tối đa của file log: 5 MB */
    public static final long MAX_LOG_FILE_SIZE = 5 * 1024 * 1024;

    /** Số ngày giữ log files */
    public static final int LOG_RETENTION_DAYS = 7;

    /** Số lượng file log tối đa */
    public static final int MAX_LOG_FILES = 10;

    // ═══════════════════════════════════════════════════════
    // LOG COLORS (ANSI Codes for Console)
    // ═══════════════════════════════════════════════════════

    /** Reset color */
    public static final String COLOR_RESET = "\u001B[0m";

    /** Debug color: Cyan */
    public static final String COLOR_DEBUG = "\u001B[36m";

    /** Info color: White */
    public static final String COLOR_INFO = "\u001B[37m";

    /** Warning color: Yellow */
    public static final String COLOR_WARNING = "\u001B[33m";

    /** Error color: Red */
    public static final String COLOR_ERROR = "\u001B[31m";

    /** Success color: Green */
    public static final String COLOR_SUCCESS = "\u001B[32m";

    // ═══════════════════════════════════════════════════════
    // LOG FORMAT
    // ═══════════════════════════════════════════════════════

    /**
     * Format template cho log message
     * Pattern: [TAG] [LEVEL] [TIME] message
     * Example: [Robot] [INFO] [14:23:45.123] Robot connected successfully
     */
    public static final String LOG_FORMAT = "[%s] [%s] [%s] %s";

    /**
     * Private constructor để ngăn instantiation
     * Class này chỉ chứa static constants
     */
    private LogConstants() {
        throw new AssertionError("Cannot instantiate LogConstants class");
    }
}
