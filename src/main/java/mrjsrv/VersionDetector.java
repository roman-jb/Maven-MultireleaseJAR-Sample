package mrjsrv;

public class VersionDetector {
    public void printVersionInfo() {
        System.out.println("Using BASE implementation (Java 8+)");
        System.out.println("Features: Basic functionality");
        System.out.println("Available APIs: Traditional Java 8 APIs");
    }

    public String getImplementationVersion() {
        return "Base (Java 8+)";
    }
}