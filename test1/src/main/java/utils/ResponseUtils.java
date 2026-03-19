package utils;

import org.apache.hc.core5.http.Header;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;

import java.util.Arrays;

public class ResponseUtils {

    public static String getHeader(CloseableHttpResponse response, String headerName) {
        return Arrays.stream(response.getHeaders())
                .filter(h -> h.getName().equalsIgnoreCase(headerName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Header not found"))
                .getValue();
    }

    public static boolean headerIsPresent(CloseableHttpResponse response, String headerName) {
        return Arrays.stream(response.getHeaders())
                .anyMatch(h -> h.getName().equalsIgnoreCase(headerName));
    }
}