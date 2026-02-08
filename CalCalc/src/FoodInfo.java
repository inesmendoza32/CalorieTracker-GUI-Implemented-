public class FoodInfo {
    private String name;
    private int Calories;
    private int Protein;
    private int Carbs;
    private int Fats;

    public FoodInfo(String name, int calories, int protein, int carbs, int fats) {
        this.name = name;
        Calories = calories;
        Protein = protein;
        Carbs = carbs;
        Fats = fats;
    }

    public FoodInfo() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCalories() {
        return Calories;
    }

    public void setCalories(int calories) {
        Calories = calories;
    }

    public int getProtein() {
        return Protein;
    }

    public void setProtein(int protein) {
        Protein = protein;
    }

    public int getCarbs() {
        return Carbs;
    }

    public void setCarbs(int carbs) {
        Carbs = carbs;
    }

    public int getFats() {
        return Fats;
    }

    public void setFats(int fats) {
        Fats = fats;
    }

    public void Enterfood() {
        System.out.println("Please Enter the food name. ");

    }
}
