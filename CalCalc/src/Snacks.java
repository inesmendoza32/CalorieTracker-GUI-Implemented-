public class Snacks extends FoodInfo{
    public Snacks(String name, int calories, int protein, int carbs, int fats) {
        super(name, calories, protein, carbs, fats);
    }


    public Snacks() {
        super();
    }

    public void showSnacks() {
        System.out.println("---- Snacks Item ----");
        System.out.println("Name: " + getName());
        System.out.println("Calories: " + getCalories());
        System.out.println("Protein: " + getProtein() + "g");
        System.out.println("Carbs: " + getCarbs() + "g");
        System.out.println("Fats: " + getFats() + "g");
        System.out.println("------------------------");
    }
}

