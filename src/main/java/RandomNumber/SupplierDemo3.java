package RandomNumber;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

public class SupplierDemo3 {
    public static void main(String[] args) {
        Supplier<Integer> randomUsingThreadLocal = () -> ThreadLocalRandom.current().nextInt(1, 101); // 1–100
        System.out.println("Random number (ThreadLocalRandom): " + randomUsingThreadLocal.get());
    }
}
