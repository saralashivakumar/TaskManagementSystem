package apiutils;

public class StatusCodeHandler {
	public static String getMessage(int code) {

        switch (code) {
            case 200: return "200 - Success";
            case 201: return "201 - Created";
            case 301: return "301 - Redirect";
            case 400: return "400 - Bad Request";
            case 401: return "401 - Unauthorized";
            case 403: return "403 - Forbidden";
            case 404: return "404 - Not Found";
            case 409: return "409 - Conflict";
            case 415: return "415 - Unsupported Media";
            case 422: return "422 - Validation Error";
            case 500: return "500 - Server Error";
            case 503: return "503 - Server Down";
            default: return "Unknown Status";
        }
    }
}
