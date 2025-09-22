package DiffExamples;

import java.util.function.Supplier;
import java.time.LocalDateTime;

public class CurrentSystemTime {
    public static void main(String[] args) {
        Supplier<LocalDateTime> timeSupplier = () -> LocalDateTime.now();
        System.out.println("Current time: " + timeSupplier.get());
    }
}
