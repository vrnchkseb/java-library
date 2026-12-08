
package library.servlets;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class ServletUtils {

    public static void setupResponse(HttpServletResponse response) {
        response.setContentType("application/json;charset=UTF-8");
    }

    public static void sendError(HttpServletResponse response, int status, String message)
            throws IOException {

        response.setStatus(status);
        response.getWriter().print(
                "{\"error\":\"" + escapeJson(message) + "\"}"
        );
    }

    public static String getBodyParameter(String body, String name) {
        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);
            String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            if (key.equals(name)) {
                return parts.length > 1
                        ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                        : "";
            }
        }
        return null;
    }

    public static String escapeJson(String text) {
        if (text == null) {
            return "";
        }

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            switch (c) {
                case '"' -> result.append("\\\"");
                case '\\' -> result.append("\\\\");
                case '\n' -> result.append("\\n");
                case '\r' -> result.append("\\r");
                case '\t' -> result.append("\\t");
                default -> {
                    if (c < 32) {
                        result.append(String.format("\\u%04x", (int) c));
                    } else {
                        result.append(c);
                    }
                }
            }
        }

        return result.toString();
    }
}
