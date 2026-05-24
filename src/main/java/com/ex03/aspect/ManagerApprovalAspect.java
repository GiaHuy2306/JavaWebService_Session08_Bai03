package com.ex03.aspect;

import com.ex03.security.UserContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ManagerApprovalAspect {

    @Before("""
        @annotation(
            com.ex03.customer_annotation
            .RequireManagerApproval
        )
    """)
    public void verifyManager() {

        String role = UserContext.getRole();

        if (!"MANAGER".equals(role)) {

            throw new SecurityException(
                    "Manager role required"
            );
        }
    }
}
