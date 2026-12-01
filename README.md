# Grocery Manager

## Description

The application will be a grocery management and weekly meal-planning dashboard. Users will be able to create an unlimited number of meals for each day of a recurring Sunday–Saturday week. Each day will contain meals, each meal will contain recipes, and each recipe will contain its required ingredients. Grocery items and recipes can be reused across multiple meals without creating duplicate entries.

Originally, I wanted the application to generate a consolidated shopping list that combines repeated grocery items and calculates their total required quantities and that users would be able to export this list into a text file with one click, making it convenient to use while shopping at the supermarket. Due to time constraints, I couldn't complete the shopping list part and had to stop at the Meal Plan.

## Data Types

| Data Type | Purpose                                               | Examples                                                       |
| --------- | ----------------------------------------------------- | -------------------------------------------------------------- |
| Double    | Stores decimal values for quantities.                 | fractional grocery quantities                                  |
| String    | Stores names and text descriptions.                   | Grocery names, meal names, recipe names, categories            |
| Integer   | Stores whole-number values.                           | IDs, whole-number quantities                                   |
| DayOfWeek | Represents the days of the recurring weekly schedule. | Sunday, Monday, Tuesday, Wednesday, Thursday, Friday, Saturday |

## Phase 2: Planned Method Signatures

The following methods are planned for implementation in Phase 2. They will manage grocery items, recipes, weekly meal planning, and shopping-list generation.

### 1. Grocery Management

These methods will allow users to create, remove, update, and retrieve grocery items.

```java
public void addGrocery(GroceryItem item);
public void removeGrocery(int groceryID);
public void updateGrocery(GroceryItem item);
public GroceryItem getGrocery(int groceryID);
public List<GroceryItem> getAllGroceries();
```

### 2. Recipe and Ingredient Management

These methods will allow users to create reusable recipes and associate grocery ingredients with them.

```java
public void addRecipe(Recipe recipe);
public void removeRecipe(int recipeID);
public void updateRecipe(Recipe recipe);
public void addIngredient(int recipeID, int groceryID, double quantity);
public void removeIngredient(int recipeID, int groceryID);
public void updateIngredientQuantity(int recipeID, int groceryID, double quantity);
public List<RecipeIngredient> getRecipeIngredients(int recipeID);
```

### 3. Weekly Meal Planning

These methods will allow users to organize meals by day and reuse recipes throughout the week.

```java
public void addMeal(DayOfWeek day, String mealName);
public void removeMeal(int mealID);
public void updateMeal(int mealID, String mealName);
public void addRecipeToMeal(int mealID, int recipeID);
public void removeRecipeFromMeal(int mealID, int recipeID);
public List<Meal> getMealsForDay(DayOfWeek day);
```

### 4. Shopping List and text Export

These methods will generate a consolidated shopping list and export it to an text file.

```java
public List<ShoppingListItem> generateShoppingList();
public void exportShoppingList(String filePath) throws IOException;
```

### 5. JTable Methods

The custom `GroceryTableModel` class will extend Java's `AbstractTableModel` and provide the data displayed in the grocery JTable.

```java
public int getRowCount();
public int getColumnCount();
public String getColumnName(int column);
public Object getValueAt(int row, int column);
public void setValueAt(Object value, int row, int column);
public boolean isCellEditable(int row, int column);
```

These methods will control how grocery information appears in the JTable, including retrieving, displaying, and editing individual cell values.

### Look and Feel (View)

The application will use a JTabbedPane with tabs for groceries, recipes, meals, meal plan, and shopping list. The recipes tab will have a master-detail split view of a recipes JList on the left side and a ingredients JTable on the right side showing the ingredient, quantity, and unit. The meals tab will have a JList to add how ever many meals the user has (ex: Breakfast, morning snack, lunch, afternoon snack, supper). The meal plan tab will be a JTable to display everything. The shopping list will have all the combined groceries shown by category with a JButton for exporting to a text file.

## Usage

In order to start the Shopping List GUI program, you need to compile it and then run it with the following commands:

1. `find src -name "*.java" -print0 | xargs -0 javac -d out && cp -R src/img out/`
2. `java -cp "out" Main`
