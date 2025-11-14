package com.airport.robotdemo.core.constants;

/**
 * Robot-specific constants
 * Chứa các hằng số liên quan đến CSJ Robot
 *
 * <p>Class này định nghĩa các constant cho:
 * - Thông tin kết nối Robot
 * - Loại Robot (TIMO, ALICE)
 * - Trạng thái Robot
 * - Tốc độ di chuyển và xoay
 * - Biểu cảm Robot
 * - Mức pin
 * - Navigation settings
 * - Voice settings
 * </p>
 *
 * @author Airport Robot Team
 * @version 1.0.0
 * @since 2024-11-13
 */
public class RobotConstants {

    // ═══════════════════════════════════════════════════════
    // CONNECTION SETTINGS
    // ═══════════════════════════════════════════════════════

    /** IP mặc định của Robot CSJ */
    public static final String DEFAULT_ROBOT_IP = "192.168.99.101";

    /** Port mặc định của Robot CSJ */
    public static final int DEFAULT_ROBOT_PORT = 60002;

    /** Số lần retry kết nối tối đa */
    public static final int CONNECTION_RETRY_MAX = 3;

    /** Delay giữa các lần retry (ms) */
    public static final int CONNECTION_RETRY_DELAY = 2000;

    // ═══════════════════════════════════════════════════════
    // ROBOT TYPES
    // ═══════════════════════════════════════════════════════

    /** Robot thế hệ TIMO */
    public static final String ROBOT_TYPE_TIMO = "TIMO";

    /** Robot thế hệ ALICE */
    public static final String ROBOT_TYPE_ALICE = "ALICE";

    // ═══════════════════════════════════════════════════════
    // ROBOT STATES
    // ═══════════════════════════════════════════════════════

    /** Trạng thái: Rảnh rỗi */
    public static final String STATE_IDLE = "idle";

    /** Trạng thái: Đang di chuyển */
    public static final String STATE_MOVING = "moving";

    /** Trạng thái: Đang điều hướng */
    public static final String STATE_NAVIGATING = "navigating";

    /** Trạng thái: Đang sạc */
    public static final String STATE_CHARGING = "charging";

    /** Trạng thái: Lỗi */
    public static final String STATE_ERROR = "error";

    /** Trạng thái: Đang nói */
    public static final String STATE_SPEAKING = "speaking";

    /** Trạng thái: Đang lắng nghe */
    public static final String STATE_LISTENING = "listening";

    /** Trạng thái: Đang nhận diện khuôn mặt */
    public static final String STATE_FACE_DETECTING = "face_detecting";

    // ═══════════════════════════════════════════════════════
    // MOVEMENT SPEEDS (Linear velocity)
    // ═══════════════════════════════════════════════════════

    /** Dừng hẳn */
    public static final float SPEED_STOP = 0.0f;

    /** Tốc độ chậm */
    public static final float SPEED_SLOW = 0.3f;

    /** Tốc độ bình thường */
    public static final float SPEED_NORMAL = 0.5f;

    /** Tốc độ nhanh */
    public static final float SPEED_FAST = 0.8f;

    /** Tốc độ tối đa */
    public static final float SPEED_MAX = 1.0f;

    // ═══════════════════════════════════════════════════════
    // ROTATION SPEEDS (Angular velocity)
    // ═══════════════════════════════════════════════════════

    /** Xoay chậm */
    public static final float ROTATION_SLOW = 0.3f;

    /** Xoay bình thường */
    public static final float ROTATION_NORMAL = 0.5f;

    /** Xoay nhanh */
    public static final float ROTATION_FAST = 0.8f;

    // ═══════════════════════════════════════════════════════
    // EXPRESSIONS (Biểu cảm)
    // ═══════════════════════════════════════════════════════

    /** Biểu cảm: Bình thường */
    public static final String EXPR_NORMAL = "normal";

    /** Biểu cảm: Vui vẻ */
    public static final String EXPR_HAPPY = "happy";

    /** Biểu cảm: Buồn */
    public static final String EXPR_SAD = "sad";

    /** Biểu cảm: Giận dữ */
    public static final String EXPR_ANGRY = "angry";

    /** Biểu cảm: Ngạc nhiên */
    public static final String EXPR_SURPRISED = "surprised";

    /** Biểu cảm: Đang suy nghĩ */
    public static final String EXPR_THINKING = "thinking";

    /** Biểu cảm: Ngủ */
    public static final String EXPR_SLEEPING = "sleeping";

    /** Biểu cảm: Nhấp nháy mắt */
    public static final String EXPR_BLINKING = "blinking";

    // ═══════════════════════════════════════════════════════
    // BATTERY LEVELS (%)
    // ═══════════════════════════════════════════════════════

    /** Pin cực thấp - cần sạc ngay */
    public static final int BATTERY_CRITICAL = 10;

    /** Pin thấp - nên sạc */
    public static final int BATTERY_LOW = 20;

    /** Pin bình thường */
    public static final int BATTERY_NORMAL = 50;

    /** Pin đầy */
    public static final int BATTERY_FULL = 100;

    // ═══════════════════════════════════════════════════════
    // NAVIGATION SETTINGS
    // ═══════════════════════════════════════════════════════

    /** Độ chính xác điều hướng (meters) */
    public static final double NAVIGATION_PRECISION = 0.5;

    /** Số lần retry navigation tối đa */
    public static final int MAX_RETRY_NAVIGATION = 3;

    /** Khoảng cách an toàn tránh chướng ngại vật (meters) */
    public static final double OBSTACLE_SAFE_DISTANCE = 0.8;

    // ═══════════════════════════════════════════════════════
    // VOICE SETTINGS
    // ═══════════════════════════════════════════════════════

    /** Ngưỡng góc wake-up (degrees) */
    public static final int WAKEUP_ANGLE_THRESHOLD = 30;

    /** Ngưỡng confidence nhận diện giọng nói (%) */
    public static final int CONFIDENCE_THRESHOLD = 60;

    /** Volume TTS mặc định (0-100) */
    public static final int DEFAULT_TTS_VOLUME = 80;

    /** Tốc độ TTS mặc định (0.5 - 2.0) */
    public static final float DEFAULT_TTS_SPEED = 1.0f;

    /**
     * Private constructor để ngăn instantiation
     * Class này chỉ chứa static constants
     */
    private RobotConstants() {
        throw new AssertionError("Cannot instantiate RobotConstants class");
    }
}

