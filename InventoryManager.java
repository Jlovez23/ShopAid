import java.util.*;
import java.io.*;

public class InventoryManager{
	Ingredientlist Ingredients = new Ingredientlist();

	public static void main(String[] args){
		InventoryManager a = new InventoryManager();
	}

	public InventoryManager(){
		this.loadList();
		this.start();
		this.saveList();
	}

	public void removeIngredient(){
		boolean keepGoing = true;
		String ingredientName = "";
		Scanner input = new Scanner(System.in);
		while(keepGoing){
			System.out.println("input the name of the ingredient you want to remove.");
			ingredientName = input.nextLine();
			System.out.println("You entered " + ingredientName);
			System.out.print("Confirm? (Y/N): ");
			String answer = input.nextLine();
			if (answer.equalsIgnoreCase("Y"))
				keepGoing = false;
		}
		for (int i = 0; i < Ingredients.size(); i++) {
			if (Ingredients.get(i).getName().equalsIgnoreCase(ingredientName)){
				Ingredients.remove(i);
				System.out.println(ingredientName + " removed.");
				return;
			}
		}
		System.out.println("Ingredient not found.");
	}

	public void quantityUpdater(){
		Scanner input = new Scanner(System.in);
		int quantity = 0;
		displayInventory();
		System.out.println("What item are we updating?");
		String response = input.nextLine();
		Ingredient ingredient = search(response);
		if (ingredient == null)
			return;
		System.out.println("How much do you have now?");
		response = input.nextLine();
		try{
			quantity = Integer.parseInt(response);
		}
		catch (NumberFormatException e){
			System.out.println("Please enter a valid number.");
		}
		ingredient.setQuantity(quantity);
		ingredient.print();
	}

	public Ingredient search(String response){
		for (Ingredient ingredient : Ingredients){
			if (ingredient.getName().equalsIgnoreCase(response)){
				System.out.println(ingredient.getName() + " found!");
				return ingredient;
			}
		}		
		System.out.println("Item not found" + " you entered " + response);
		return null;
	}

	public void addIngredient(){
		String name = Checker("Name");	
		int quantity = 0;
		int MinimumStock = 0;
		String Squantity = Checker("quantity");
		try {
			quantity = Integer.parseInt(Squantity);
		}
		catch (NumberFormatException e){
			System.out.println("Please enter a valid number.");
		}
		
		String SMinimumStock = Checker("Minimum Stock");
		try {
			MinimumStock = Integer.parseInt(SMinimumStock);
		}
		catch (NumberFormatException e) {
			System.out.println("Please enter a valid number.");
		}

		Ingredients.add(new Ingredient(name, quantity, MinimumStock));
	}

	public String Checker(String Attribute){
		boolean keepGoing = true;
		String Response = "";
		Scanner input = new Scanner(System.in);
		while(keepGoing){
			System.out.println("Please input the " + Attribute + " of your item");
			Response = input.nextLine();
			System.out.println("You entered: " + Response);
			System.out.println("Confirm? (Y/N): ");
			String answer = input.nextLine();
			if (answer.equalsIgnoreCase("Y")) 
				keepGoing = false;
		}
		return Response;
	}


	public void start(){
		boolean keepGoing = true;
		while(keepGoing){
			String response = Menu();
			if (response.equals("0")){
				System.out.println("Have a great time shopping!");
				keepGoing = false;
			}
			else if (response.equals("1"))
				quantityUpdater();

			else if (response.equals("2"))
				displayShoppinglist();

			else if (response.equals("3"))
				addIngredient();

			else if (response.equals("4"))
				removeIngredient();

			else if (response.equals("5"))
				displayInventory();

			else
				System.out.println("invalid input");
		}
	}

	public String Menu(){
		String response;
		System.out.println("\nList Menu\n");
		System.out.println("0) Quit");
		System.out.println("1) Update Quantities");
		System.out.println("2) Display Shopping List");
		System.out.println("3) Add an ingredient");
		System.out.println("4) Remove an ingredient");
		System.out.println("5) Display entire inventory");
		System.out.print("\nAction: ");
		Scanner input = new Scanner(System.in);
		response = input.nextLine();
		return response;
	}

	public void loadSample(){
		Ingredients.add(new Ingredient("Milk", 1, 0));
		Ingredients.add(new Ingredient("Eggs", 12, 6));
		Ingredients.add(new Ingredient("Bread", 16, 6));
		Ingredients.add(new Ingredient("Chicken", 2, 1));
		Ingredients.add(new Ingredient("Ground Beef", 2, 1));
		Ingredients.add(new Ingredient("Apples", 4, 1));
		Ingredients.add(new Ingredient("Potatoes", 6, 2));
		Ingredients.add(new Ingredient("Onions", 2, 1));
		Ingredients.add(new Ingredient("Cereal", 2, 1));
		Ingredients.add(new Ingredient("Spaghetti noodles", 2, 1));
		Ingredients.add(new Ingredient("Macaroni noodles", 2, 1));
		Ingredients.add(new Ingredient("Peanut Butter", 1, 0));
		Ingredients.add(new Ingredient("Jelly", 1, 0));
	}

	public void loadList(){
		try {
			FileInputStream fis = new FileInputStream("Shoppinglist.dat");
			ObjectInputStream ois = new ObjectInputStream(fis);

			Ingredients = (Ingredientlist) ois.readObject();

			ois.close();
			fis.close();

			System.out.println("List loaded.");
		}
		catch(Exception e) {
			System.out.println("No data loaded.");
			System.out.println("Load sample data? (Y/N)\nWarning! this will wipe any previous data!!! only do on first use or if data is corrupted!");
			Scanner input = new Scanner(System.in);
			String Response = input.nextLine();
			if (Response.equalsIgnoreCase("Y"))
				loadSample();
		}
	}
	
	public void saveList(){
		try {
			FileOutputStream fos = new FileOutputStream("Shoppinglist.dat");
			ObjectOutputStream oos = new ObjectOutputStream(fos);

			oos.writeObject(Ingredients);

			oos.close();
			fos.close();
			System.out.println("List saved.");
		}
		catch(Exception e) {
			System.out.println("Save failed.");
			System.out.println(e.getMessage());
		}
	}
	

	public void displayShoppinglist(){
		sortInventory("2");
		for (Ingredient ingredient : Ingredients){
		       if (ingredient.getMinimumStock() >= ingredient.getQuantity())
		       		ingredient.print();	       
		}
	}

	public void displayInventory(){
		Scanner input = new Scanner(System.in);
		System.out.println("Would you like Inventory sorted by Name or Quantity?");
		System.out.println("1) Name");
		System.out.println("2) Quantity");
		String response = input.nextLine();
		sortInventory(response);
		for (Ingredient ingredient : Ingredients){
			ingredient.print();
		}
	}

	private void sortInventory(String response){
		if(response.equals("1"))
			Ingredients.sort(Comparator.comparing(Ingredient::getName));
		else if(response.equalsIgnoreCase("2"))
			Ingredients.sort(Comparator.comparingInt(Ingredient::getQuantity));
	}
}

class Ingredientlist extends ArrayList<Ingredient>{}
