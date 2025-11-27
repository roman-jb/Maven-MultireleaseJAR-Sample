package mrjsrv;

import java.util.random.RandomGenerator;

public class VersionDetector {
    public void printVersionInfo() {
        System.out.println("Using JAVA 21 implementation");
        System.out.println("Features: Virtual threads, Pattern matching for switch, Record patterns");

        // Java 21 specific: Virtual threads
        Thread virtualThread = Thread.ofVirtual().start(() -> {
            System.out.println("Running in a virtual thread (Java 21)!");
        });

        try {
            virtualThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Java 21: Pattern matching for switch
        demonstratePatternMatchingSwitch("Java 21 Feature");

        // SequencedCollection (Java 21)
        var list = java.util.List.of("first", "second", "third");
        System.out.println("First element using Java 21 SequencedCollection: " + list.getFirst());
    }

    private void demonstratePatternMatchingSwitch(Object obj) {
        String result = switch (obj) {
            case String s when s.length() > 5 -> "Long string: " + s;
            case String s -> "Short string: " + s;
            case Integer i -> "Integer: " + i;
            case null -> "null value";
            default -> "Unknown type";
        };
        System.out.println("Pattern matching switch result: " + result);
    }

    public String getImplementationVersion() {
        return "Java 21";
    }
}