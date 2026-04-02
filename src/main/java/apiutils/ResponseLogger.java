package apiutils;

import io.restassured.response.Response;
import reporting.ExtentTestManager;

public class ResponseLogger {

    public static void log(Response res) {

        String body = res.asPrettyString();

        // 🔥 Remove base64 (fix UI issue)
        body = body.replaceAll("\"image_base64\":\".*?\"", "\"image_base64\":\"[REMOVED]\"");

        // 🔥 Limit size (optional but recommended)
        if (body.length() > 3000) {
            body = body.substring(0, 3000) + "\n...TRUNCATED...";
        }

        // ✅ Status Code
        ExtentTestManager.getTest().info(
            "<b style='color:cyan;'>Status Code:</b> " + res.getStatusCode()
        );

        // ✅ FINAL FIXED SCROLLABLE RESPONSE
        ExtentTestManager.getTest().info(
            "<details open>" +
            "<summary><b style='color:orange;'>Response (Click to collapse)</b></summary>" +

            "<div style='height:250px; overflow:auto; " +
            "background:#1e1e1e; padding:10px; border-radius:5px; " +
            "pointer-events:auto;' " +
            "onmouseenter=\"this.focus();\" tabindex='0'>" +

            "<pre style='margin:0; white-space:pre-wrap; word-break:break-all;'>" +
            body +
            "</pre></div></details>"
        );
    }
}