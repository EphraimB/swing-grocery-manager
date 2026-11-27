package view;

import java.awt.BorderLayout;
import java.awt.ScrollPane;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

import controller.RecipeController;
import model.Recipe;
import model.RecipeListModel;

/**
 *
 * RecipePanel.java
 *
 * Author: Ephraim Becker
 *
 * The recipe list
 */
public class RecipePanel extends JPanel {

    public RecipePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        // Add a panel for the +/- buttons
        JPanel recipeManagementPanel = new JPanel();

        // Add a button for adding a recipe
        JButton addRecipeButton = new JButton("+");
        recipeManagementPanel.add(addRecipeButton);

        // Add a button for removing a recipe
        JButton removeRecipeButton = new JButton("-");
        recipeManagementPanel.add(removeRecipeButton);

        add(recipeManagementPanel, BorderLayout.NORTH);

        // Initialize the recipe list model
        RecipeListModel recipeListModel = new RecipeListModel(new ArrayList<>());

        RecipeController recipeController = new RecipeController(addRecipeButton, recipeListModel);

        // Create a new JList with the recipe list model
        JList<Recipe> recipeList = new JList<>(recipeListModel);

        // Only allow one selection at a time
        recipeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Adds the list to the JPanel
        add(new JScrollPane(recipeList), BorderLayout.CENTER);

    }
}
