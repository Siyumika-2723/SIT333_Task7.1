package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginServiceUnitTest {

    private static final String VALID_USER = "ahsan";
    private static final String VALID_PASS = "ahsan_pass";
    private static final String VALID_DOB  = "1990-01-15";

    @Test
    public void testLogin_AllCorrect_ReturnsTrue() {
        Assert.assertTrue(LoginService.login(VALID_USER, VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_WrongUsername_ReturnsFalse() {
        Assert.assertFalse(LoginService.login("wronguser", VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_WrongPassword_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, "wrongpass", VALID_DOB));
    }

    @Test
    public void testLogin_WrongDob_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, "1991-05-20"));
    }

    @Test
    public void testLogin_AllWrong_ReturnsFalse() {
        Assert.assertFalse(LoginService.login("x", "y", "2000-01-01"));
    }

    @Test
    public void testLogin_NullUsername_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(null, VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_NullPassword_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, null, VALID_DOB));
    }

    @Test
    public void testLogin_NullDob_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, null));
    }

    @Test
    public void testLogin_EmptyUsername_ReturnsFalse() {
        Assert.assertFalse(LoginService.login("", VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_EmptyPassword_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, "", VALID_DOB));
    }

    @Test
    public void testLogin_EmptyDob_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, ""));
    }

    @Test
    public void testLogin_DobWrongFormat_SlashSeparator_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, "15/01/1990"));
    }

    @Test
    public void testLogin_DobNotADate_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, "not-a-date"));
    }

    @Test
    public void testLogin_DobImpossibleMonth_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, "1990-13-01"));
    }

    @Test
    public void testLogin_DobImpossibleDay_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, VALID_PASS, "1990-01-32"));
    }

    @Test
    public void testLogin_WhitespaceUsername_ReturnsFalse() {
        Assert.assertFalse(LoginService.login("   ", VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_CaseSensitiveUsername_ReturnsFalse() {
        Assert.assertFalse(LoginService.login("Ahsan", VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_CaseSensitivePassword_ReturnsFalse() {
        Assert.assertFalse(LoginService.login(VALID_USER, "Ahsan_Pass", VALID_DOB));
    }

    @Test
    public void testIsValidDate_ValidDate_ReturnsTrue() {
        Assert.assertTrue(LoginService.isValidDate("2000-06-15"));
    }

    @Test
    public void testIsValidDate_InvalidString_ReturnsFalse() {
        Assert.assertFalse(LoginService.isValidDate("abc"));
    }
}