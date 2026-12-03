public class PhishingCheckerTest {
    public static void main(String[] args) {
        PhishingChecker checker = new PhishingChecker();
        int passed = 0;
        int total = 6;
        if (!checker.isPhishing("https://google.com")) {
            System.out.println("Test 1 PASSED: Safe URL");
            passed++;
        } else System.out.println("Test 1 FAILED");
        if (checker.isPhishing("http://facebook.com@fake.com")) {
            System.out.println("Test 2 PASSED: @ detected");
            passed++;
        } else System.out.println("Test 2 FAILED");
        if (checker.isPhishing("http://192.168.1.1/login")) {
            System.out.println("Test 3 PASSED: IP detected");
            passed++;
        } else System.out.println("Test 3 FAILED");
        if (checker.isPhishing("http://example.com/login-verify")) {
            System.out.println("Test 4 PASSED: login-verify detected");
            passed++;
        } else System.out.println("Test 4 FAILED");
        if (checker.isPhishing("http://example.com/free-prize")) {
            System.out.println("Test 5 PASSED: free-prize detected");
            passed++;
        } else System.out.println("Test 5 FAILED");
        if (!checker.isPhishing(null) && !checker.isPhishing("")) {
            System.out.println("Test 6 PASSED: Null/Empty handled");
            passed++;
        } else System.out.println("Test 6 FAILED");
        System.out.println("Result: " + passed + "/" + total + " tests passed");
    }
}
