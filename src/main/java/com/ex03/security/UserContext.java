package com.ex03.security;

public class UserContext {
    private static final ThreadLocal<String> otp
            = new ThreadLocal<>();

    private static final ThreadLocal<String> role
            = new ThreadLocal<>();

    public static void set(
            String currentOtp,
            String currentRole) {

        otp.set(currentOtp);
        role.set(currentRole);
    }

    public static String getOtp() {
        return otp.get();
    }

    public static String getRole() {
        return role.get();
    }

    public static void clear() {
        otp.remove();
        role.remove();
    }
}
