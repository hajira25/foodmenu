package FoodMenuProject;


	public class Food {
	    
		 int id;
	    String name;
	    String type;
	    String description;
	    int cost;
	    String quantity;
		

	    public Food(int id, String name, String type, String description, int cost, String quantity) {
	        this.id = id;
	        this.name = name;
	        this.type = type;
	        this.description = description;
	        this.cost = cost;
	        this.quantity = quantity;
	    }

	    @Override
	    public String toString() {
	        return String.format("%-5d %-15s %-15s %-20s %-6d %-10s",
	                id, name, type, description, cost, quantity);
	    }
	}


