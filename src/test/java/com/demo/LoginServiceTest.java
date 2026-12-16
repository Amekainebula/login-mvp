package com.demo;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
class LoginServiceTest {
    LoginService s = new LoginService();
    String u = "admin", p = "password123";

    @Test void valid() { // TC-001
        String token = s.login(u,p);
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }
    @Test void wrong() { // TC-002
        assertNull(s.login(u,"wrongpass"));
    }
    @ParameterizedTest // TC-003
    @NullAndEmptySource
    void missing(String x) {
        assertNull(s.login(x,p));
        assertNull(s.login(u,x));
    }
    @Test void unknown() { // TC-004
        assertNull(s.login("guest",p));
    }
}
