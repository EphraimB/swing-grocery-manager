package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;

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
}
