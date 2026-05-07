package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginServiceUnitTest {

    @Test
    public void testLoginSuccessStudentId() {
        Assert.assertTrue(LoginService.login("s224613835", "vasu_pass", "2003-06-13"));
    }

    @Test
    public void testLoginSuccessVasu() {
        Assert.assertTrue(LoginService.login("vasu", "vasu_pass", "2003-06-13"));
    }

    @Test
    public void testLoginSuccessAhsan() {
        Assert.assertTrue(LoginService.login("ahsan", "ahsan_pass", "1990-01-01"));
    }

    @Test
    public void testLoginSuccessTestUser() {
        Assert.assertTrue(LoginService.login("testuser", "test_pass", "2000-12-31"));
    }

    @Test
    public void testLoginWrongUsername() {
        Assert.assertFalse(LoginService.login("wrong", "vasu_pass", "2003-06-13"));
    }

    @Test
    public void testLoginWrongPassword() {
        Assert.assertFalse(LoginService.login("vasu", "wrong_pass", "2003-06-13"));
    }

    @Test
    public void testLoginWrongDob() {
        Assert.assertFalse(LoginService.login("vasu", "vasu_pass", "1980-01-01"));
    }

    @Test
    public void testLoginNullUsername() {
        Assert.assertFalse(LoginService.login(null, "vasu_pass", "2003-06-13"));
    }

    @Test
    public void testLoginNullPassword() {
        Assert.assertFalse(LoginService.login("vasu", null, "2003-06-13"));
    }

    @Test
    public void testLoginNullDob() {
        Assert.assertFalse(LoginService.login("vasu", "vasu_pass", null));
    }

    @Test
    public void testLoginEmptyUsername() {
        Assert.assertFalse(LoginService.login("", "vasu_pass", "2003-06-13"));
    }

    @Test
    public void testLoginEmptyPassword() {
        Assert.assertFalse(LoginService.login("vasu", "", "2003-06-13"));
    }

    @Test
    public void testLoginEmptyDob() {
        Assert.assertFalse(LoginService.login("vasu", "vasu_pass", ""));
    }
    
    @Test
    public void testLoginAllWrong() {
        Assert.assertFalse(LoginService.login("wrong", "wrong", "wrong"));
    }

    @Test
    public void testLoginWrongCaseUsername() {
        Assert.assertFalse(LoginService.login("VASU", "vasu_pass", "2003-06-13"));
    }

    @Test
    public void testLoginWrongCasePassword() {
        Assert.assertFalse(LoginService.login("vasu", "VASU_PASS", "2003-06-13"));
    }
}
