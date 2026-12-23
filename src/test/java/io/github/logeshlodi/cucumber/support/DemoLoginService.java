package io.github.logeshlodi.cucumber.support;

import java.util.Objects;

/**
 * In-memory stand-in for a login page.
 *
 * <p>The original lesson typed into the OrangeHRM demo site. A learning suite
 * should not fail because a public demo is slow or redesigned, so the same
 * Gherkin now drives this deterministic service. The optional {@code @ui}
 * lesson still shows a real browser.
 *
 * <p>The credentials are the public demo pair printed on the OrangeHRM login
 * page, not a secret. Real suites read credentials from environment variables
 * or a secret store, never from feature files.
 */
public final class DemoLoginService {

    public static final String DASHBOARD = "dashboard";
    public static final String INVALID = "Invalid credentials";
    public static final String REQUIRED = "Username and password are required";

    private static final String DEMO_USER = "Admin";
    private static final String DEMO_PASSWORD = "admin123";

    private boolean pageOpen;
    private String result;

    public void openLoginPage() {
        pageOpen = true;
        result = null;
    }

    public void signIn(String username, String password) {
        if (!pageOpen) {
            throw new IllegalStateException("Open the login page first");
        }
        if (isBlank(username) || isBlank(password)) {
            result = REQUIRED;
        } else if (Objects.equals(DEMO_USER, username) && Objects.equals(DEMO_PASSWORD, password)) {
            result = DASHBOARD;
        } else {
            result = INVALID;
        }
    }

    public String result() {
        return result;
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
