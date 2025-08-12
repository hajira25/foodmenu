package FoodMenuProject;
import java.util.*;

public class FoodMenu implements FoodOperations {
    ArrayList<Food> foodList = new ArrayList<>();

    public void addFood(Food food) {
        foodList.add(food);
        System.out.println("✅ Food added successfully!");
    }

    public void editFood(int id, Food updatedFood) {
        for (int i = 0; i < foodList.size(); i++) {
            if (foodList.get(i).id == id) {
                foodList.set(i, updatedFood);
                System.out.println("✏️ Food updated successfully!");
                return;
            }
        }
        System.out.println("❌ Food not found!");
    }

    public void deleteFood(int id) {
        Iterator<Food> it = foodList.iterator();
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove();
                System.out.println("🗑️ Food deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Food not found!");
    }

    public void searchFood(String name) {
        boolean found = false;
        for (Food f : foodList) {
            if (f.name.toLowerCase().contains(name.toLowerCase())) {
                System.out.println(f);
                found = true;
            }
        }
        if (!found) System.out.println("❌ No food found with that name!");
    }

    public void displayAllFoods() {
        if (foodList.isEmpty()) {
            System.out.println("🍽️ No food items available!");
            return;
        }
        System.out.printf("%-5s %-15s %-15s %-20s %-6s %-10s\n",
                "ID", "Name", "Type", "Description", "Cost", "Quantity");
        for (Food f : foodList) {
            System.out.println(f);
        }
    }
}
