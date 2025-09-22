package DiffExamples;

import java.util.function.Supplier;

public class SupplyingDefaultString {
    public static void main(String[] args) {
        Supplier<String> defaultString = () -> "Default Value";
        System.out.println("Supplied: " + defaultString.get());
    }
}
