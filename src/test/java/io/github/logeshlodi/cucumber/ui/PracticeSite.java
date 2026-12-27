package io.github.logeshlodi.cucumber.ui;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.SimpleFileServer;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.util.Locale;

/**
 * Where the Page Object lesson opens its practice shop.
 *
 * <p>By default that is the live SauceDemo practice shop. With
 * {@code cucumber.ui.site=local} (or {@code UI_SITE=local}; the
 * {@code ui-local} Maven profile sets it) it serves the bundled mirror in
 * {@code src/test/resources/practice-site} on a free localhost port instead,
 * using the file server built into the JDK (Java 18+), so pull-request CI needs
 * no public website.
 *
 * <p>Changed Dec 2026: the lesson used to open only the bundled page, so it
 * never ran on a live site. Live is now the default for learners; the bundled
 * page mirrors SauceDemo's sign-in, product list and menu.
 *
 * <p>One server is shared by the whole run (started on first use, stopped
 * when the JVM exits). This is one of the few places a singleton fits: the
 * server is read-only and every scenario may use it in parallel.
 */
public final class PracticeSite {

    /** The public practice shop. Its sign-in page prints the demo users and password. */
    public static final String LIVE_URL = "https://www.saucedemo.com/";

    private static HttpServer server;

    private PracticeSite() {
    }

    /** The live shop, or the bundled mirror when {@code cucumber.ui.site} is {@code local}. */
    public static String baseUrl() {
        String site = DriverFactory.setting("cucumber.ui.site", "UI_SITE", "live").trim();
        return switch (site.toLowerCase(Locale.ROOT)) {
            case "live" -> LIVE_URL;
            case "local" -> localUrl();
            default -> throw new IllegalArgumentException(
                    "Unknown cucumber.ui.site '" + site + "'. Use live or local.");
        };
    }

    /** Bundled mirror's URL, for example {@code http://localhost:41234/}. */
    public static synchronized String localUrl() {
        if (server == null) {
            server = SimpleFileServer.createFileServer(
                    new InetSocketAddress(InetAddress.getLoopbackAddress(), 0),
                    siteRoot(),
                    SimpleFileServer.OutputLevel.NONE);
            server.start();
            Runtime.getRuntime().addShutdownHook(new Thread(() -> server.stop(0), "practice-site-stop"));
        }
        // "localhost" rather than 127.0.0.1, so a browser in a Docker container on the host network can reach it too.
        return "http://localhost:" + server.getAddress().getPort() + "/";
    }

    private static Path siteRoot() {
        URL index = PracticeSite.class.getResource("/practice-site/index.html");
        if (index == null) {
            throw new IllegalStateException("practice-site/index.html is missing from the test classpath");
        }
        try {
            return Path.of(index.toURI()).getParent();
        } catch (URISyntaxException exception) {
            throw new IllegalStateException("Cannot locate the practice site", exception);
        }
    }
}
