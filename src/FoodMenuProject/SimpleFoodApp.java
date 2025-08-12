package FoodMenuProject;

import java.util.*;

public class SimpleFoodApp {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
        FoodMenu menu = new FoodMenu();

        // Default data
        menu.addFood(new Food(1, "Pizza", "Fast Food", "Cheesy delight", 250, "2 slices"));
        menu.addFood(new Food(2, "Burger", "Fast Food", "Chicken patty", 150, "1 piece"));

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Open food menu");
            System.out.println("2. Search the food");
            System.out.println("3. Show all the food items");
            System.out.println("4. Operate on food list");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("A. Display all food items");
                    System.out.println("B. Display random food items");
                    System.out.println("C. Display particular food by ID");
                    char opt = sc.next().toUpperCase().charAt(0);
                    sc.nextLine();
                    if (opt == 'A') {
                        menu.displayAllFoods();
                    } else if (opt == 'B') {
                        Collections.shuffle(menu.foodList);
                        menu.displayAllFoods();
                    } else if (opt == 'C') {
                        System.out.print("Enter Food ID: ");
                        int id = sc.nextInt();
                        boolean found = false;
                        for (Food f : menu.foodList) {
                            if (f.id == id) {
                                System.out.println(f);
                                found = true;
                            }
                        }
                        if (!found) System.out.println("❌ Food not found!");
                    }
                    break;

                case 2:
                    System.out.print("Enter food name to search: ");
                    String name = sc.nextLine();
                    menu.searchFood(name);
                    break;

                case 3:
                    menu.displayAllFoods();
                    break;

                case 4:
                    System.out.println("A. Add food");
                    System.out.println("B. Edit food");
                    System.out.println("C. Delete food");
                    char dbOpt = sc.next().toUpperCase().charAt(0);
                    sc.nextLine();
                    if (dbOpt == 'A') {
                        System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Name: "); String fname = sc.nextLine();
                        System.out.print("Enter Type: "); String ftype = sc.nextLine();
                        System.out.print("Enter Description: "); String fdesc = sc.nextLine();
                        System.out.print("Enter Cost: "); int fcost = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Quantity: "); String fqty = sc.nextLine();
                        menu.addFood(new Food(id, fname, ftype, fdesc, fcost, fqty));
                    } else if (dbOpt == 'B') {
                        System.out.print("Enter ID to edit: "); int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter New Name: "); String fname = sc.nextLine();
                        System.out.print("Enter New Type: "); String ftype = sc.nextLine();
                        System.out.print("Enter New Description: "); String fdesc = sc.nextLine();
                        System.out.print("Enter New Cost: "); int fcost = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter New Quantity: "); String fqty = sc.nextLine();
                        menu.editFood(id, new Food(id, fname, ftype, fdesc, fcost, fqty));
                    } else if (dbOpt == 'C') {
                        System.out.print("Enter ID to delete: "); int id = sc.nextInt();
                        menu.deleteFood(id);
                    }
                    break;

                case 5:
                    System.out.println("🚪 Exiting...");
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
    
    
}
