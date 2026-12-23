package io.github.logeshlodi.cucumber.ui;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.SimpleFileServer;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

/**
 * Serves {@code src/test/resources/practice-site} on a free localhost port,
 * using the file server built into the JDK (Java 18+), so the UI lessons need
 * no public website.
 *
 * <p>One server is shared by the whole run (started on first use, stopped
 * when the JVM exits). This is one of the few places a singleton fits: the
 * server is read-only and every scenario may use it in parallel.
 */
public final class PracticeSite {

    private static HttpServer server;

    private PracticeSite() {
    }

    /** Base URL, for example {@code http://localhost:41234/}. */
    public static synchronized String baseUrl() {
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
        } catch (URISyntaxException e) {
            throw new IllegalStateException("Cannot locate the practice site", e);
        }
    }
}
