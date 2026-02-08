public class Breakfast extends FoodInfo{

    public Breakfast(String name, int calories, int protein, int carbs, int fats) {
        super(name, calories, protein, carbs, fats);
    }


    public Breakfast() {
        super();
    }

    public void showBreakfast() {
        System.out.println("---- Breakfast Item ----");
        System.out.println("Name: " + getName());
        System.out.println("Calories: " + getCalories());
        System.out.println("Protein: " + getProtein() + "g");
        System.out.println("Carbs: " + getCarbs() + "g");
        System.out.println("Fats: " + getFats() + "g");
        System.out.println("------------------------");
    }
}
