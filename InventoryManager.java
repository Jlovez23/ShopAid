import java.util.*;
import java.io.*;

public class InventoryManager{
	Ingredientlist Ingredients = new Ingredientlist();

	public static void main(String[] args){
		InventoryManager a = new InventoryManager;
		a.start();
	}

	public void RemoveIngredient(){
		boolean keepGoing = true
		Scanner input = new Scanner(System.in);
		while(keepGoing){
			System.out.println("input the name of the ingredient you want to remove.");
			String ingredientName = input.nextLine();
			System.out.println("You entered " + ingredientName;
			System.out.print("Confirm? (Y/N): ");
			String answer = input.nextLine();
			if (answer.equalsIgnoreCase("Y"))
				keepGoing = false
		}
		for (int i = 0; i < Ingredients.size(); i++) {
			if (ingredients.get(i).getName().equalsIgnoreCase(ingredientName)){
				Ingredients.remove(i);
				System.out.println(ingredientName + " removed.");
				return;
			}
		}
		System.out.println("Ingredient not found.");
	}

	public void QuantityUpdater(){
	}

	public void addIngredient(){
		String name = Checker("Name");	
		
		String Squantity = Checker("quantity");
		try {
			int quantity = Integer.parseInt(Squantity);
		}
		catch (NumberFormatException e){
			System.out.println("Please enter a valid number.");
		}
		
		String SMinimumStock = Checker("Minimum Stock");
		try {
			int MinimumStock = Integer.parseInt(SMinimumStock);
		}
		catch (NumberFormatException e) {
			System.out.println("Please enter a valid number.");
		}

		Ingredient.add(new Ingredient(name, quantity, MinimumStock);
	}

	public String Checker(String Attribute){
		boolean keepGoing = true
		String Response
		while(keepGoing){
			System.out.println("Please input the" + Attribute + "  of your item);
			Response = input.nextLine();
			System.out.println("You entered: " + Response);
			System.out.println("Confirm? (Y/N): ");
			String answer = input.nextLine();
			if (answer.equalsIgnoreCase("Y")) 
				keepGoing = false;
		}
		return Response
	}


	public void start(){
		boolean keepGoing = true;
		while(keepGoing){
			String response = Menu();
			if (response.equals("0")){
				System.out.println("Have a great time shopping!");
				keepGoing = false;
			}
			if (response.equals("1")
				QuantityUpdater();

			if (response.equals("2")
				displayShoppinglist();

			if (response.equals("3")
				addIngredients();

			if (response.equals("4")
				removeIngredients();

			if (response.equals("5")
				displayInventory();

			else
				System.out.println("invalid input");

	}

	public String Menu(){
		String response;
		System.out.println("\nList Menu\n");
		System.out.println("0) Quit");
		System.out.println("1) Update Quantities");
		System.out.println("2) Display Shopping List");
		System.out.println("3) Add Items");
		System.out.print("\nAction: ");
		Scanner input = new Scanner(System.in);
		response = input.nextLine();
		return response;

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

	public void loadCustomers(){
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
	}

	public void displayShoppinglist(){
	}

	public void displayInventory(){
	}

	private sortInventroy(){
	}

class Ingredientlist extends ArrayList<Ingredient>{}
