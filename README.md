## Mermaid UML
```
classDiagram

class Ingredient{
    - Name : String
    - Quantity : int
    - minimum stock level : int
    + Ingredient(String Name, int Quantity, int minimumStock)
    + getName() : String
    + getQuantity() : int
    + getMinimumStock() : int
    + setQuantity() : int
}

class InventoryManager{
    ArrayList<Ingredient> Inventory
    + InventoryManager()
    + RemoveIngredient(Ingredient item)
    + addIngredient(Ingredient item)
    + display()
    - sortInventory()
}

InventoryManager --* Ingredient
```
