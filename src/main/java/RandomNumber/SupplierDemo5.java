package RandomNumber;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierDemo5 {
    public static void main(String[] args) {
        Random rand = new Random();
        Supplier<Integer> randomUsingStream = () -> rand.ints(1, 1, 101) // generate 1 int between 1–100
                .findFirst()
                .getAsInt();
        System.out.println("Random number (Streams): " + randomUsingStream.get());
    }
}
