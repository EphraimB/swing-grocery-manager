package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;

/**
 *
 * MealsListModel.java
 *
 * Author: Ephraim Becker
 *
 * The meals list model
 */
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

    /**
     * Updates the meal name to the provided name
     *
     * @param meal The meal
     * @param name The provided meal name
     */
    public void updateMeal(Meals meal, String name) {
        // Sets the meal name to the provided name
        meal.setName(name);
    }

    /**
     * Removes the recipe from the list of recipes
     *
     * @param id
     */
    public void removeMeal(int id) {
        // Removes from the model at the id
        remove(id);

        // Loops over the meals
        for (int i = 0; i < meals.size(); i++) {
            // Checks if the index is equaled to the id
            if (i == id) {
                // Removes from the meals ArrayList
                meals.remove(meals.get(i));
            }
        }
    }
}
