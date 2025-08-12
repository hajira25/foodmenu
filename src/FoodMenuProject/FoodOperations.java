package FoodMenuProject;

public interface FoodOperations {
    void addFood(Food food);
    void editFood(int id, Food updatedFood);
    void deleteFood(int id);
    void searchFood(String name);
    void displayAllFoods();
}
