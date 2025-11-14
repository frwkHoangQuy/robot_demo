package com.airport.robotdemo.core.constants;

/**
 * Application-wide constants
 * Chứa tất cả các hằng số dùng chung trong ứng dụng Airport Robot Demo
 *
 * <p>Class này định nghĩa các constant cho:
 * - Thông tin ứng dụng
 * - Shared Preferences keys
 * - Language codes (hỗ trợ 30+ ngôn ngữ)
 * - Intent extras
 * - Date/Time formats
 * - Timeout values
 * - Module names
 * - Request/Result codes
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public class AppConstants {

    // ═══════════════════════════════════════════════════════
    // APPLICATION INFO
    // ═══════════════════════════════════════════════════════

    /** Tên ứng dụng */
    public static final String APP_NAME = "Airport Robot Demo";

    /** Phiên bản ứng dụng */
    public static final String APP_VERSION = "1.0.0";

    /** Package name */
    public static final String APP_PACKAGE = "com.airport.robotdemo";

    // ═══════════════════════════════════════════════════════
    // SHARED PREFERENCES
    // ═══════════════════════════════════════════════════════

    /** Tên file SharedPreferences */
    public static final String PREF_NAME = "AirportRobotPreferences";

    /** Key: Lần đầu chạy app */
    public static final String PREF_FIRST_RUN = "pref_first_run";

    /** Key: Ngôn ngữ hiện tại */
    public static final String PREF_LANGUAGE = "pref_language";

    /** Key: Sử dụng Mock Robot hay không */
    public static final String PREF_USE_MOCK = "pref_use_mock";

    /** Key: IP của Robot */
    public static final String PREF_ROBOT_IP = "pref_robot_ip";

    /** Key: Port của Robot */
    public static final String PREF_ROBOT_PORT = "pref_robot_port";

    /** Key: API Key */
    public static final String PREF_API_KEY = "pref_api_key";

    /** Key: User Key */
    public static final String PREF_USER_KEY = "pref_user_key";

    /** Key: Enable debug log */
    public static final String PREF_DEBUG_LOG = "pref_debug_log";

    // ═══════════════════════════════════════════════════════
    // LANGUAGE CODES (ISO 639-1)
    // ═══════════════════════════════════════════════════════

    /** Tiếng Anh */
    public static final String LANG_ENGLISH = "en";

    /** Tiếng Việt */
    public static final String LANG_VIETNAMESE = "vi";

    /** Tiếng Trung */
    public static final String LANG_CHINESE = "zh";

    /** Tiếng Hàn */
    public static final String LANG_KOREAN = "ko";

    /** Tiếng Nhật */
    public static final String LANG_JAPANESE = "ja";

    /** Tiếng Thái */
    public static final String LANG_THAI = "th";

    /** Tiếng Pháp */
    public static final String LANG_FRENCH = "fr";

    /** Tiếng Đức */
    public static final String LANG_GERMAN = "de";

    /** Tiếng Tây Ban Nha */
    public static final String LANG_SPANISH = "es";

    // ═══════════════════════════════════════════════════════
    // INTENT EXTRAS
    // ═══════════════════════════════════════════════════════

    /** Extra: Tên module */
    public static final String EXTRA_MODULE_NAME = "extra_module_name";

    /** Extra: Chế độ Mock */
    public static final String EXTRA_IS_MOCK = "extra_is_mock";

    /** Extra: Debug mode */
    public static final String EXTRA_DEBUG_MODE = "extra_debug_mode";

    /** Extra: Navigation Point */
    public static final String EXTRA_NAVIGATION_POINT = "extra_navigation_point";

    /** Extra: Passenger Info */
    public static final String EXTRA_PASSENGER_INFO = "extra_passenger_info";

    /** Extra: Flight Info */
    public static final String EXTRA_FLIGHT_INFO = "extra_flight_info";

    /** Extra: Face ID */
    public static final String EXTRA_FACE_ID = "extra_face_id";

    // ═══════════════════════════════════════════════════════
    // DATE TIME FORMATS
    // ═══════════════════════════════════════════════════════

    /** Format: yyyy-MM-dd */
    public static final String DATE_FORMAT = "yyyy-MM-dd";

    /** Format: HH:mm:ss */
    public static final String TIME_FORMAT = "HH:mm:ss";

    /** Format: yyyy-MM-dd HH:mm:ss */
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /** Format cho log: HH:mm:ss.SSS */
    public static final String LOG_TIME_FORMAT = "HH:mm:ss.SSS";

    /** Format giờ chuyến bay: HH:mm */
    public static final String FLIGHT_TIME_FORMAT = "HH:mm";

    // ═══════════════════════════════════════════════════════
    // TIMEOUT VALUES (milliseconds)
    // ═══════════════════════════════════════════════════════

    /** Timeout kết nối Robot: 10 giây */
    public static final int CONNECTION_TIMEOUT = 10000;

    /** Timeout điều hướng: 30 giây */
    public static final int NAVIGATION_TIMEOUT = 30000;

    /** Timeout nhận diện khuôn mặt: 5 giây */
    public static final int FACE_DETECTION_TIMEOUT = 5000;

    /** Timeout nhận diện giọng nói: 8 giây */
    public static final int SPEECH_TIMEOUT = 8000;

    /** Timeout API call: 15 giây */
    public static final int API_TIMEOUT = 15000;

    /** Timeout loading dialog: 30 giây */
    public static final int LOADING_TIMEOUT = 30000;

    // ═══════════════════════════════════════════════════════
    // MODULE NAMES
    // ═══════════════════════════════════════════════════════

    /** Module: Tương tác giọng nói */
    public static final String MODULE_VOICE = "Voice Interaction";

    /** Module: Điều hướng thông minh */
    public static final String MODULE_NAVIGATION = "Smart Navigation";

    /** Module: Nhận diện khuôn mặt */
    public static final String MODULE_FACE = "Face Recognition";

    /** Module: Hành động Robot */
    public static final String MODULE_ACTION = "Robot Actions";

    /** Module: Cài đặt hệ thống */
    public static final String MODULE_SETTINGS = "System Settings";

    /** Module: Khuyến mãi */
    public static final String MODULE_PROMOTION = "Promotions";

    /** Module: Chatbot AI */
    public static final String MODULE_CHATBOT = "AI Chatbot";

    // ═══════════════════════════════════════════════════════
    // REQUEST CODES
    // ═══════════════════════════════════════════════════════

    /** Request: Tất cả quyền */
    public static final int REQUEST_PERMISSIONS = 1001;

    /** Request: Quyền Camera */
    public static final int REQUEST_CAMERA = 1002;

    /** Request: Quyền Audio */
    public static final int REQUEST_AUDIO = 1003;

    /** Request: Quyền Storage */
    public static final int REQUEST_STORAGE = 1004;

    /** Request: Quyền Location */
    public static final int REQUEST_LOCATION = 1005;

    // ═══════════════════════════════════════════════════════
    // RESULT CODES
    // ═══════════════════════════════════════════════════════

    /** Kết quả: Thành công */
    public static final int RESULT_SUCCESS = 2001;

    /** Kết quả: Thất bại */
    public static final int RESULT_FAILED = 2002;

    /** Kết quả: Bị hủy */
    public static final int RESULT_CANCELLED = 2003;

    /** Kết quả: Timeout */
    public static final int RESULT_TIMEOUT = 2004;

    /**
     * Private constructor để ngăn instantiation
     * Class này chỉ chứa static constants
     */
    private AppConstants() {
        throw new AssertionError("Cannot instantiate AppConstants class");
    }
}

