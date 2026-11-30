Ingredient.class: Ingredient.java
	javac -g Ingredient.java

InventoryManager.class: Ingredient.class InventoryManager.java
	javac -g InventoryManager.java

run: InventoryManager.class
	java InventoryManager

clean: 
	rm *.class
