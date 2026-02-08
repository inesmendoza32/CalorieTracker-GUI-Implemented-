public class Lunch extends FoodInfo{
    public Lunch(String name, int calories, int protein, int carbs, int fats) {
        super(name, calories, protein, carbs, fats);
    }

    public Lunch() {
    }

    public void showLunch() {
        System.out.println("---- Lunch Item ----");
        System.out.println("Name: " + getName());
        System.out.println("Calories: " + getCalories());
        System.out.println("Protein: " + getProtein() + "g");
        System.out.println("Carbs: " + getCarbs() + "g");
        System.out.println("Fats: " + getFats() + "g");
        System.out.println("------------------------");
    }
}
