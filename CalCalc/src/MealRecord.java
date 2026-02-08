public class MealRecord {
    private String mealType;
    private FoodInfo food;

    public MealRecord(String mealType, FoodInfo food) {
        this.mealType = mealType;
        this.food = food;
    }

    public String getMealType() {
        return mealType;
    }

    public FoodInfo getFood() {
        return food;
    }

    @Override
    public String toString() {
        return mealType + " -> " +
                "Food: " + food.getName() +
                ", Calories: " + food.getCalories() +
                ", Protein: " + food.getProtein() +
                ", Carbs: " + food.getCarbs() +
                ", Fats: " + food.getFats();
    }
}
