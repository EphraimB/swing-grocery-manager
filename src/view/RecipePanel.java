package view;

import controller.RecipeController;
import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import model.Recipe;
import model.RecipeListModel;
import utils.AppFonts;

/**
 *
 * RecipePanel.java
 *
 * Author: Ephraim Becker
 *
 * The recipe list
 */
public class RecipePanel extends JPanel {

    JList<Recipe> recipeList;

    public RecipePanel(Stepper stepper) {
        // Set to a border layout
        setLayout(new BorderLayout());

        // Add a panel for the add/edit/remove buttons
        RecipeManagement recipeManagement = new RecipeManagement();
        add(recipeManagement, BorderLayout.NORTH);

        // Initialize the recipe list model
        RecipeListModel recipeListModel = new RecipeListModel(new ArrayList<>());

        // Create a new JList with the recipe list model
        recipeList = new JList<>(recipeListModel);
        recipeList.setFont(AppFonts.text(30f));

        // Initialize the controller
        RecipeController recipeController = new RecipeController(recipeManagement, recipeListModel, this, stepper);

        // Only allow one selection at a time
        recipeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Adds the list to the JPanel
        add(new JScrollPane(recipeList), BorderLayout.CENTER);
    }

    // Expose the recipe list
    public JList<Recipe> getRecipeList() {
        return recipeList;
    }
}
