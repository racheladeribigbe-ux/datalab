import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * CerealRunner3 - Data Analysis Methods
 *
 * Activity 3: Complete three analysis methods
 *
 * This file includes a complete main method that will test your work.
 * DO NOT EDIT the main method - only complete the three method stubs above it.
 */
public class CerealRunner3 {
    // Static ArrayList to hold all cereal data
    private static ArrayList<Cereal> cereals;

    /**
     * Part A: Filter cereals by carbs per cup
     *
     * Returns cereals with carbs-per-cup between min and max (inclusive).
     *
     * Algorithm:
     * 1. Create empty result ArrayList
     * 2. Loop through all cereals
     * 3. Calculate carbsPerCup for each
     * 4. If in range, add to result
     * 5. Return result ArrayList
     *
     * @param min minimum carbs per cup (inclusive)
     * @param max maximum carbs per cup (inclusive)
     * @return ArrayList of cereals meeting criteria
     */
    public static ArrayList<Cereal> filterCarbsPerCup(int min, int max) {
        ArrayList<Cereal> result = new ArrayList();
        for (Cereal scanner : cereals) {
            double carbsPerCup = scanner.getCarbohydrates() / scanner.getCups();
            if (carbsPerCup >= min && carbsPerCup <= max)
                result.add(scanner);
        }

        return result; // Replace with your code
    }

    /**
     * Part B: Find cereal with highest fiber percentage
     *
     * Returns the Cereal with the highest fiber-to-calorie ratio.
     *
     * Algorithm:
     * 1. Handle edge case (empty list)
     * 2. Start with first cereal as best
     * 3. Loop through remaining cereals
     * 4. Compare fiber percentages
     * 5. Track the best
     * 6. Return best cereal
     *
     * Remember: Cast to (double) to avoid integer division!
     *
     * @return Cereal with highest fiber percentage, or null if empty
     */
    public static Cereal highestPercentFiber() {
        if (cereals.size() == 0)
            return null;
        // starts by making the first one the best
        Cereal best = cereals.get(0);

        for (Cereal scanner : cereals) {
            double scannerFiber = scanner.getFiber() / scanner.getCalories();
            double bestFiber = best.getFiber() / best.getCalories();
            if (scannerFiber > bestFiber) {
                // you found a better cereal
                best = scanner;
            }

        }

        // return the best cereal you found
        return best;

    }

    /**
     * Part C: Calculate net carbs
     *
     * Net carbs = carbohydrates - fiber
     *
     * @param c the Cereal to analyze
     * @return net carbs
     */
    public static double findNetCarbs(Cereal c) {

        return c.getCarbohydrates() - c.getFiber();
    }

    /**
     * Activity 4, Part A: Remove the impossible cereals
     *
     * Removes every cereal with more fiber than carbohydrates from the list,
     * and returns how many it removed.
     *
     * Algorithm:
     * 1. Start a count at 0
     * 2. Loop through the list backward, from the last index down to 0
     * 3. If a cereal's fiber is more than its carbohydrates, remove it
     * and add 1 to the count
     * 4. Return the count
     *
     * Remember: Removing shifts every later cereal down one index. Walking
     * forward skips the cereal after each one removed, and a for-each loop
     * throws a ConcurrentModificationException.
     *
     * @return the number of cereals removed
     */
    public static int removeImpossible() {
        int count = 0;
        for (int i = cereals.size() - 1; i >= 0; i--) {
            Cereal snack = cereals.get(i);
            if (snack.getCarbohydrates() < snack.getFiber()) {
                // remove
                cereals.remove(i);
                // count
                count++;
            }

        }

        return count; // Replace with your code
    }

    /**
     * Activity 4, Part B: Average carbohydrates under a calorie limit
     *
     * Returns the average carbohydrates of the cereals with no more than
     * maxCalories calories, or 0.0 if no cereal is that light.
     *
     * Algorithm:
     * 1. Start a total and a count at 0
     * 2. Loop through all cereals
     * 3. If a cereal has no more than maxCalories calories, add its
     * carbohydrates to the total and 1 to the count
     * 4. If the count is 0, return 0.0
     * 5. Return the total divided by the count
     *
     * Remember: Divide by how many you kept, not by the list's size, and cast
     * to (double) before dividing.
     *
     * @param maxCalories the most calories a cereal may have (inclusive)
     * @return the average carbohydrates of the cereals kept, or 0.0 if none
     */
    public static double averageCarbs(int maxCalories) {
        double total = 0;
        int count = 0;
        for (Cereal c : cereals) {
            if (c.getCalories() <= maxCalories) {
                total += c.getCarbohydrates();
                count++;
            }
        }
        if (count == 0)
            return 0.0;
        return (double) total / count;
    }

    // ========================================================================
    // DO NOT EDIT BELOW THIS LINE
    // The main method will test your three methods above
    // ========================================================================

    /**
     * Main method - tests all three analysis methods
     */
    public static void main(String[] args) {
        // Load cereal data from CSV file
        cereals = new ArrayList<Cereal>();

        try {
            File cerealFile = new File("cerealSubset.csv");
            Scanner fileScanner = new Scanner(cerealFile);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                String name = parts[0];
                int calories = Integer.parseInt(parts[1]);
                int fiber = Integer.parseInt(parts[2]);
                int carbohydrates = Integer.parseInt(parts[3]);
                double cups = Double.parseDouble(parts[4]);

                Cereal c = new Cereal(name, calories, fiber, carbohydrates, cups);
                cereals.add(c);
            }

            fileScanner.close();
            System.out.println("Loaded " + cereals.size() + " cereals.\n");

        } catch (FileNotFoundException e) {
            System.out.println("Error: cerealSubset.csv not found!");
            return;
        }

        // Test Method 1: filterCarbsPerCup
        System.out.println("=== Cereals with 15-20 carbs per cup ===");
        ArrayList<Cereal> moderateCarbCereals = filterCarbsPerCup(15, 20);
        if (moderateCarbCereals != null) {
            System.out.println("Found " + moderateCarbCereals.size() + " cereals:");
            for (Cereal c : moderateCarbCereals) {
                double carbsPerCup = c.getCarbohydrates() / c.getCups();
                System.out.printf("  %s (%.1f carbs/cup)%n", c.getName(), carbsPerCup);
            }
        }

        // Test Method 2: highestPercentFiber
        System.out.println("\n=== Cereal with Highest Fiber Percentage ===");
        Cereal fiberChamp = highestPercentFiber();
        if (fiberChamp != null) {
            double fiberPercent = ((double) fiberChamp.getFiber() / fiberChamp.getCalories()) * 100;
            System.out.printf("%s has %.1f%% fiber%n", fiberChamp.getName(), fiberPercent);
            System.out.println(fiberChamp);
        }

        // Test Method 3: findNetCarbs (first 5 cereals)
        System.out.println("\n=== Net Carbs Examples ===");
        for (int i = 0; i < 5 && i < cereals.size(); i++) {
            Cereal c = cereals.get(i);
            double netCarbs = findNetCarbs(c);
            System.out.printf("%s: %.0f net carbs (Total: %d, Fiber: %d)%n",
                    c.getName(), netCarbs, c.getCarbohydrates(), c.getFiber());
        }

        // Data Validation Test - Part C
        System.out.println("\n=== Data Validation: Testing Specific Cereals ===");
        for (Cereal c : cereals) {
            if (c.getName().equals("All-Bran with Extra Fiber") ||
                    c.getName().equals("Apple Jacks") ||
                    c.getName().equals("Cocoa Puffs")) {
                System.out.println("\nCereal: " + c.getName() + ", NetCarbs: " + findNetCarbs(c));
            }
        }

        System.out.println("\n--- Reflection Questions ---");
        System.out.println("1. Which cereal has negative net carbs? Why is this impossible?");
        System.out.println("2. What does this tell you about the quality of this data set?");
    }
}
