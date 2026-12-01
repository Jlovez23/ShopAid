## Mermaid UML
```
classDiagram

class Ingredient{
    - Name : String
    - quantity : int
    - minimumStock : int
    + Ingredient(String Name, int quantity, int minimumStock)
    + getName() : String
    + getQuantity() : int
    + getMinimumStock() : int
    + setQuantity() : void
    + print() : void
}

class InventoryManager{
    ArrayList<Ingredient> Inventory
    + InventoryManager() : void
    + RemoveIngredient() : void
    + addIngredient() : void
    + quantityUpdater() : void
    + search(String response) : Ingredient
    + Checker(String Attribute) : String
    + start() : void
    + Menu() : String
    + loadSample() : void
    + loadList() : void
    + saveList() : void
    + displayShoppinglist() : void
    + displayInventory() : void
    - sortInventory()
}

InventoryManager --* Ingredient
```

## InventoryManager
```
removeIngredient(){
    initialize boolean, String, Scanner variables
    create while loop
        print a request for name of an ingredient desired for removal
        print response to confirm
        make String answer = confirmation response
        if answer = yes
            keepgoing false
    
    for loop up to Ingredients size
        if ingredients name equals user input
            remove ingredient from Ingredients
            print ingredient name + removed
            return to break method

    print Ingredient not found if goes through for loop without a match
}

Checker(String Attribute){
    initialize boolean, string, Scanner variables
    create while loop
        print "input " + Attribute input from what ever method calling + " of item"
        response = input
        Print response to confirm
        ask for confirmation
        if answer = Y
            keepGoing false

    return Response
}

displayShoppinglist(){
    sortInventory by Quantity
    for all Ingredients
        if Ingredient minimumStock >= Ingredients quantity
            print Ingredient
}

sortInventory(String response){
    if response equals 1
        sort Ingredients by name
    else if response equals 2
        sort Ingredients by Quantity
}
```

