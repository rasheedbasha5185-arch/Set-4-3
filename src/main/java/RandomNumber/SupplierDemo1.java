package RandomNumber;

import java.util.function.Supplier;

public class SupplierDemo1 {
    public static void main(String[] args) {
        Supplier<Integer> randomUsingMath = () -> (int)(Math.random() * 100); // 0–99
        System.out.println("Random number (Math.random): " + randomUsingMath.get());
    }
}
