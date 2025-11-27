package mrjsrv;

import java.util.random.RandomGenerator;

public class VersionDetector {
    public void printVersionInfo() {
        System.out.println("Using JAVA 17 implementation");
        System.out.println("Features: Sealed classes, Pattern matching, RandomGenerator");

        // Java 17 specific: RandomGenerator API
        RandomGenerator random = RandomGenerator.getDefault();
        System.out.println("Random number using Java 17 RandomGenerator: " + random.nextInt(100));

        // Java 17: Text blocks (from Java 15, but commonly used in 17)
        String textBlock = """
                Multi-line text block
                Available in Java 17
                """;
        System.out.println(textBlock.strip());

        demonstratePatternMatching("Hello from Java 17");
    }

    private void demonstratePatternMatching(Object obj) {
        // Java 17: Pattern matching for instanceof
        if (obj instanceof String s) {
            System.out.println("Pattern matching: String length = " + s.length());
        }
    }

    public String getImplementationVersion() {
        return "Java 17";
    }
}