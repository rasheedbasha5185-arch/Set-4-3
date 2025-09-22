package RandomNumber;

import java.security.SecureRandom;
import java.util.function.Supplier;

public class SupplierDemo4 {
    public static void main(String[] args) {
        SecureRandom secureRandom = new SecureRandom();
        Supplier<Integer> randomUsingSecure = () -> secureRandom.nextInt(1000); // 0–999
        System.out.println("Random number (SecureRandom): " + randomUsingSecure.get());
    }
}
