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

    JList<Recipe> recipeList;

    public RecipePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Add a panel for the +/|/- buttons
        RecipeManagement recipeManagement = new RecipeManagement();
        add(recipeManagement, BorderLayout.NORTH);

        // Initialize the recipe list model
        RecipeListModel recipeListModel = new RecipeListModel(new ArrayList<>());

        // Create a new JList with the recipe list model
        recipeList = new JList<>(recipeListModel);

        RecipeController recipeController = new RecipeController(recipeManagement, recipeListModel, this);

        // Only allow one selection at a time
        recipeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Adds the list to the JPanel
        add(new JScrollPane(recipeList), BorderLayout.CENTER);
    }

    public JList<Recipe> getRecipeList() {
        return recipeList;
    }
}
