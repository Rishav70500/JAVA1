import java.util.ArrayList;
import java.util.Scanner;

public class SumIntegersAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by space:");
        String inputLine = sc.nextLine();

        // Split input string by spaces
        String[] inputs = inputLine.split("\\s+");

        // Parse each string to Integer and store in ArrayList
        for (String str : inputs) {
            try {
                Integer num = Integer.parseInt(str); // Parsing string to int (autoboxed to Integer)
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("'" + str + "' is not a valid integer. Skipping...");
            }
        }

        // Calculate sum using unboxing in enhanced for-loop
        int sum = 0;
        for (Integer num : numbers) { // num is unboxed automatically to int
            sum += num;
        }

        System.out.println("Total sum: " + sum);
        sc.close();
    }
}
