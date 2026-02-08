import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Menu menu = new Menu();

        ArrayList<MealRecord> meals = new ArrayList<>(); // Stores all meals

        boolean running = true;

        while (running) {
            menu.showMenu();
            System.out.println("5. View all meals");
            System.out.println("6. Show daily totals");
            System.out.println("7. Save meals to file");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int input = scnr.nextInt();

            switch (input) {
                case 1:
                    Breakfast breakfast = new Breakfast();
                    fillFood(breakfast, scnr);
                    meals.add(new MealRecord("Breakfast", breakfast));
                    breakfast.showBreakfast();
                    break;

                case 2:
                    Lunch lunch = new Lunch();
                    fillFood(lunch, scnr);
                    meals.add(new MealRecord("Lunch", lunch));
                    lunch.showLunch();
                    break;

                case 3:
                    Dinner dinner = new Dinner();
                    fillFood(dinner, scnr);
                    meals.add(new MealRecord("Dinner", dinner));
                    dinner.showDinner();
                    break;

                case 4:
                    Snacks snacks = new Snacks();
                    fillFood(snacks, scnr);
                    meals.add(new MealRecord("Snacks", snacks));
                    snacks.showSnacks();
                    break;

                case 5:
                    viewAllMeals(meals);
                    break;

                case 6:
                    showDailyTotals(meals);
                    break;

                case 7:
                    saveMealsToFile(meals);
                    break;

                case 8:
                    System.out.println("Goodbye! 👋");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scnr.close();
    }

    // ---- REUSABLE METHOD: enter food info ----
    public static void fillFood(FoodInfo food, Scanner scnr) {
        System.out.println("What is the name of the food?");
        food.setName(scnr.next());

        System.out.println("What is the calories? ");
        food.setCalories(scnr.nextInt());

        System.out.println("What is the protein? ");
        food.setProtein(scnr.nextInt());

        System.out.println("What is the carbs?");
        food.setCarbs(scnr.nextInt());

        System.out.println("What is the fats? ");
        food.setFats(scnr.nextInt());
    }

    // ---- FEATURE 1 & 2: VIEW ALL MEALS ----
    public static void viewAllMeals(ArrayList<MealRecord> meals) {
        System.out.println("\n=== ALL MEALS ENTERED ===");

        if (meals.isEmpty()) {
            System.out.println("No meals recorded yet.");
            return;
        }

        for (MealRecord meal : meals) {
            System.out.println(meal);
        }

        System.out.println("=========================\n");
    }

    // ---- FEATURE 3: DAILY TOTALS ----
    public static void showDailyTotals(ArrayList<MealRecord> meals) {
        int totalCalories = 0;
        int totalProtein = 0;
        int totalCarbs = 0;
        int totalFats = 0;

        for (MealRecord meal : meals) {
            FoodInfo f = meal.getFood();
            totalCalories += f.getCalories();
            totalProtein += f.getProtein();
            totalCarbs += f.getCarbs();
            totalFats += f.getFats();
        }

        System.out.println("\n=== DAILY TOTALS ===");
        System.out.println("Total Calories: " + totalCalories);
        System.out.println("Total Protein: " + totalProtein + "g");
        System.out.println("Total Carbs: " + totalCarbs + "g");
        System.out.println("Total Fats: " + totalFats + "g");
        System.out.println("====================\n");
    }

    // ---- FEATURE 4: SAVE TO FILE ----
    public static void saveMealsToFile(ArrayList<MealRecord> meals) {
        try (FileWriter writer = new FileWriter("meal_log.txt")) {

            for (MealRecord meal : meals) {
                writer.write(meal.toString() + "\n");
            }

            System.out.println("Meals saved to meal_log.txt");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
