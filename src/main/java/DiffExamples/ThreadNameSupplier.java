package DiffExamples;

import java.util.function.Supplier;

public class ThreadNameSupplier {
    public static void main(String[] args) {
        Supplier<String> threadSupplier = () -> Thread.currentThread().getName();
        System.out.println("Running in thread: " + threadSupplier.get());
    }
}
