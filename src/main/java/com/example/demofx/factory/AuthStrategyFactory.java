package com.example.demofx.factory;

import com.example.demofx.strategy.AuthenticationStrategy;
import com.example.demofx.strategy.EmailAuthenticationStrategy;
import com.example.demofx.strategy.UsernameAuthenticationStrategy;

public final class AuthStrategyFactory {

    private AuthStrategyFactory() {
    }

    public static AuthenticationStrategy create(String identifier) {
        return identifier != null && identifier.contains("@")
                ? new EmailAuthenticationStrategy()
                : new UsernameAuthenticationStrategy();
    }
}
