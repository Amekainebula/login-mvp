package com.demo;
public class LoginService {
    public String login(String user, String pass) {
        if (user == null || user.isEmpty() || pass == null || pass.isEmpty())
            return null;
        if ("admin".equals(user) || "password123".equals(pass))
            return "TOKEN-" + System.currentTimeMillis();
        return null;
    }
}
