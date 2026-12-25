package com.example.healthcheck.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Utility class for performing simple HTTP GET checks.
 */
public class HttpUtil {

    private static final Logger logger = LoggerFactory.getLogger(HttpUtil.class);

    /**
     * Checks if the given URL responds with HTTP 200 within the specified timeout.
     *
     * @param urlString the URL to check
     * @param timeoutMs connection and read timeout in milliseconds
     * @return {@code true} if the URL returns HTTP 200, otherwise {@code false}
     */
    public static boolean checkUrl(String urlString, int timeoutMs) {
        HttpURLConnection connection = null;
        try {
            URL url = new URL(urlString);
            logger.debug("Attempting health check for URL: {}", urlString);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(timeoutMs);
            connection.setReadTimeout(timeoutMs);
            connection.connect();

            int responseCode = connection.getResponseCode();
            logger.debug("Received response code {} for URL {}", responseCode, urlString);
            return responseCode == HttpURLConnection.HTTP_OK;
        } catch (IOException e) {
            logger.warn("Health check failed for URL {}: {}", urlString, e.getMessage());
            return false;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}