public class Ingredient{
	String name;
	int quantity;
	int minimumStock;

	public Ingredient(String name, int quantity, int minimumStock){
		this.name = name;
		this.quantity = quantity;
		this.minimumStock = minimumStock;
	}

	public String getName(){
		return this.name;
	}

	public int getQuantity(){
		return this.quantity;
	}

	public int getMinimumStock(){
		return this.minimumStock;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
