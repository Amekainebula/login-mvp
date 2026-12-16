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

    long now = 1000;
    @BeforeEach void setup() {
        LoginService.reset();
        s = new LoginService(() -> now);
    }
    void failTimes(int n) {
        for (int i=0; i<n; i++) assertNull(s.login(u,"wrongpass"));
    }
    @ParameterizedTest // TC-005, TC-006
    @CsvSource({"4,true","5,false"})
    void threshold(int n, boolean allowed) {
        failTimes(n);
        assertEquals(allowed, s.login(u,p) != null);
    }
    @Test void sixth() { // TC-007
        failTimes(5);
        assertNull(new LoginService(() -> now).login(u,p));
    }
    @Test void expiration() { // TC-008
        failTimes(5);
        now += 899999;
        assertNull(s.login(u,p));
        now++;
        assertNotNull(s.login(u,p));
    }
    @Test void clearOnSuccess() { // TC-009
        failTimes(4);
        assertNotNull(s.login(u,p));
        failTimes(1);
        assertNotNull(s.login(u,p));
    }
    @Test void ignored() { // TC-010
        failTimes(4);
        assertNull(s.login(u,""));
        assertNull(s.login("guest",p));
        assertNotNull(s.login(u,p));
    }
    @Test void fixedWindow() { // TC-011
        failTimes(5);
        now += 450000;
        failTimes(5);
        now += 450000;
        assertNotNull(s.login(u,p));
    }
}
