package payloads;

public class PayloadBuilder {

    public static String loginPayload(String username, String password) {
        return "{ \"username\":\"" + username + "\", \"password\":\"" + password + "\"}";
    }

    public static String leavePayload() {
        return "{ \"leaveType\":\"Sick\", \"days\":2 }";
    }
}