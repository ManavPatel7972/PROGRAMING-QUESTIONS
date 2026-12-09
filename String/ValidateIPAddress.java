package String;

public class ValidateIPAddress {

    public String validIPAddress(String queryIP) {

        if (queryIP.contains(".")) {
            if (isValidIPv4(queryIP)) {
                return "IPv4";
            }
        } else if (queryIP.contains(":")) {
            if (isValidIPv6(queryIP)) {
                return "IPv6";
            }
        }

        return "Neither";
    }

    public boolean isValidIPv4(String s) {

        String[] arr = s.split("\\.", -1);

        if (arr.length != 4) {
            return false;
        }

        for (int i = 0; i < arr.length; i++) {

            if (!validIPv4Part(arr[i])) {
                return false;
            }

        }

        return true;
    }

    public boolean validIPv4Part(String ip) {

        int n = ip.length();

        if (n == 0 || n > 3) {
            return false;
        }

        for (char ch : ip.toCharArray()) {

            if (ch < '0' || ch > '9') {
                return false;
            }
        }

        if (ip.charAt(0) == '0' && n > 1) {
            return false;
        }

        int num = 0;

        for (char ch : ip.toCharArray()) {
            num = num * 10 + (ch - '0');
        }

        return num >= 0 && num <= 255;
    }

    public boolean isValidIPv6(String s) {

        String[] arr = s.split(":", -1);

        if (arr.length != 8) {
            return false;
        }

        for (int i = 0; i < arr.length; i++) {
            if (!validIPv6Part(arr[i])) {
                return false;
            }
        }

        return true;
    }

    public boolean validIPv6Part(String s) {

        int n = s.length();
        boolean isValidPart = true;

        if (n < 1 || n > 4) {
            return false;
        }

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            if (!((ch >= '0' && ch <= '9') || (ch >= 'a' && ch <= 'f') || (ch >= 'A' && ch <= 'F'))) {
                isValidPart = false;
            }
        }

        return isValidPart;
    }
}
