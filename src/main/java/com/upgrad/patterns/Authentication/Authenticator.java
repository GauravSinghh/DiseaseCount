package com.upgrad.patterns.Authentication;

import com.upgrad.patterns.Middleware.AuthenticationProcessor;
import com.upgrad.patterns.Middleware.BasicAuthProcessor;
import com.upgrad.patterns.Middleware.JwtAuthProcessor;

import javax.servlet.http.HttpServletRequest;

public class Authenticator {

    public static AuthenticationProcessor GetAuthProcessor() {
        AuthenticationProcessor processor = new JwtAuthProcessor(new BasicAuthProcessor(null));
        return processor;
    }


    public static AuthenticationProvider GetAuthProvider(HttpServletRequest request) {
        if (request.getHeader("Authorization") != null)
            return new JwtAuthProvider(request.getHeader("Authorization"));
        return new BasicAuthProvider(request.getHeader("Username"), request.getHeader("Password"));
    }
}
