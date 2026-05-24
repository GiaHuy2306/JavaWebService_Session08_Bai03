package com.ex03.aspect;

import com.ex03.security.UserContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpAspect {
    @Before("""
        @annotation(
            com.ex03.customer_annotation.RequireOtp
        )
    """)
    public void verifyOtp() {

        String otp = UserContext.getOtp();

        if (!"123456".equals(otp)) {

            throw new SecurityException(
                    "Invalid OTP"
            );
        }
    }
}
