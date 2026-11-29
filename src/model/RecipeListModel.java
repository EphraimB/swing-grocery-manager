package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;

/**
 *
 * RecipeListModel.java
 *
 * Author: Ephraim Becker
 *
 * The recipe list model
 */
public class RecipeListModel extends DefaultListModel<Recipe> {

    // Class field
    private final ArrayList<Recipe> recipes = new ArrayList<>();

    /**
     * Constructor
     *
     * @param recipes The list of recipes
     */
    public RecipeListModel(List<Recipe> recipes) {
        super();

        // Loops through the recipe list
        for (Recipe recipe : recipes) {
            // Adds the item to the model
            addElement(recipe);

            // Add the item to the ArrayList
            this.recipes.add(recipe);
        }
    }

    public Recipe getRecipeById(int id) {
        // Search your recipes list
        for (Recipe recipe : recipes) {
            if (recipe.getId() == id) {
                return recipe;
            }
        }

        return null;
    }

    /**
     * Adds a recipe to the list of recipes
     *
     * @param recipe The recipe to add
     */
    public void addRecipe(Recipe recipe) {
        // Adds the item to the model
        addElement(recipe);

        // Add the item to the ArrayList
        this.recipes.add(recipe);
    }

    public void updateRecipe(Recipe recipe, String name) {
        recipe.setName(name);
    }

    /**
     * Removes the recipe from the list of recipes
     *
     * @param id
     */
    public void removeRecipe(int id) {
        // Removes from the model
        remove(id);

        // Loops through the recipes
        for (int i = 0; i < recipes.size(); i++) {
            // Checks if the index is equaled to the id
            if (i == id) {
                // Removes the recipe from the ArrayList
                recipes.remove(recipes.get(i));
            }
        }
    }
}
