package mrjsrv;

public class VersionDetector {
    public void printVersionInfo() {
        System.out.println("Using JAVA 11 implementation");
        System.out.println("Features: String enhancements, HTTP Client");

        // Java 11 specific: String.isBlank(), String.lines()
        String multiline = "Line 1\nLine 2\nLine 3";
        long lineCount = multiline.lines().count();
        System.out.println("Line count using Java 11 Stream API: " + lineCount);

        // Java 11: var keyword (local variable type inference)
        var message = "Using 'var' keyword from Java 11";
        System.out.println(message);
    }

    public String getImplementationVersion() {
        return "Java 11";
    }
}