public class HelloWorldTest {
    public static void main(String[] args) {
        String expected = "Hello World";

        String actual = getOutput();

        if (expected.equals(actual)) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }
    }

    static String getOutput() {
        return "Hello World";
    }
}
