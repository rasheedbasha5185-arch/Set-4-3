package RandomNumber;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierDemo2 {
    public static void main(String[] args) {
        Random rand = new Random();
        Supplier<Integer> randomUsingUtil = () -> rand.nextInt(100); // 0–99
        System.out.println("Random number (Random class): " + randomUsingUtil.get());
    }
}
