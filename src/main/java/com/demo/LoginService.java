package com.demo;
public class LoginService {
    public String login(String user, String pass) {
        if (user == null || user.isEmpty() || pass == null || pass.isEmpty())
            return null;
        boolean valid = "admin".equals(user) && "password123".equals(pass);
        if (valid)
            return "TOKEN-" + System.currentTimeMillis();
        return null;
    }
}
