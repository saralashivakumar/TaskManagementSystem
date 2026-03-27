package constants;

public class Endpoints {

    // 🔹 Auth APIs
    public static final String LOGIN = "/api/auth/login";
    public static final String LOGOUT = "/api/auth/logout";
    public static final String GET_ME = "/api/auth/me";
    public static final String VERIFY_OLD_PASSWORD = "/api/auth/verify-old-password";
    public static final String CHANGE_PASSWORD = "/api/auth/change-password";
    public static final String FORGOT_PASSWORD = "/api/auth/forgot-password";

    // 🔹 User APIs (ADD THESE 👇)
    public static final String CREATE_USER = "/api/users/create";   // ⚠️ update based on real API
    public static final String GET_USERS = "/api/users";            // ⚠️ update based on real API
}