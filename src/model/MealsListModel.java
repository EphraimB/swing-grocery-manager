package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;

public class MealsListModel extends DefaultListModel<Meals> {

    // Class field
    private final ArrayList<Meals> meals = new ArrayList<>();

    /**
     * Constructor
     *
     * @param meals The list of meals
     */
    public MealsListModel(List<Meals> meals) {
        super();

        // Loops through the recipe list
        for (Meals meal : meals) {
            // Adds the item to the model
            addElement(meal);

            // Add the item to the ArrayList
            this.meals.add(meal);
        }
    }

    /**
     * Adds a recipe to the list of recipes
     *
     * @param meal The meal to add
     */
    public void addMeal(Meals meal) {
        // Adds the item to the model
        addElement(meal);

        // Add the item to the ArrayList
        this.meals.add(meal);
    }

    public void updateMeal(Meals meal, String name) {
        meal.setName(name);
    }

    /**
     * Removes the recipe from the list of recipes
     *
     * @param id
     */
    public void removeMeal(int id) {
        remove(id);

        for (int i = 0; i < meals.size(); i++) {
            if (i == id) {
                meals.remove(meals.get(i));
            }
        }
    }
}
