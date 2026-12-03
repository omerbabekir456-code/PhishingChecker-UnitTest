import java.util.regex.Pattern;
public class PhishingChecker {
    public boolean isPhishing(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerUrl = url.toLowerCase();
        if (lowerUrl.contains("@")) {
            return true;
        }
        if (lowerUrl.contains("login") && lowerUrl.contains("verify")) {
            return true;
        }
        if (lowerUrl.contains("free") && lowerUrl.contains("prize")) {
            return true;
        }
        if (Pattern.matches(".*://\\d+\\.\\d+\\.\\d+\\.\\d+.*", lowerUrl)) {
            return true;
        }
        int dots = lowerUrl.length() - lowerUrl.replace(".", "").length();
        if (dots > 4) {
            return true;
        }
        return false;
    }
    public String getRiskLevel(String url) {
        if (isPhishing(url)) {
            return "HIGH RISK - Phishing";
        }
        return "SAFE";
    }
        public static void main(String[] args) {
        PhishingChecker checker = new PhishingChecker();
        String url1 = "https://google.com";
        String url2 = "http://192.168.1.1/login-verify-free-prize";
        String url3 = "http://facebook.com@fake.com";
        System.out.println(url1 + " -> " + checker.getRiskLevel(url1));
        System.out.println(url2 + " -> " + checker.getRiskLevel(url2));
        System.out.println(url3 + " -> " + checker.getRiskLevel(url3));
    }
          }
