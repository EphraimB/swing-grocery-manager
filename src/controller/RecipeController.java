package controller;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Recipe;
import model.RecipeListModel;
import view.RecipeManagement;
import view.RecipePanel;

public class RecipeController {

    public RecipeController(RecipeManagement recipeManagement, RecipeListModel recipeListModel, RecipePanel recipePanel) {
        recipeManagement.getAddRecipeButton().addActionListener(e -> {
            addRecipe(recipeListModel);
        });

        recipeManagement.getRemoveRecipeButton().addActionListener(e -> {
            removeRecipe(recipeListModel, recipePanel);
        });

        recipeManagement.getEditRecipeButton().addActionListener(e -> {
            editRecipeName(recipeListModel, recipePanel);
        });

        recipePanel.getRecipeList().addListSelectionListener(e -> {
            if (recipePanel.getRecipeList().getSelectedIndex() >= 0) {
                recipeManagement.getRemoveRecipeButton().setEnabled(true);
                recipeManagement.getEditRecipeButton().setEnabled(true);
            } else {
                recipeManagement.getRemoveRecipeButton().setEnabled(false);
                recipeManagement.getEditRecipeButton().setEnabled(false);
            }
        });
    }

    public void addRecipe(RecipeListModel recipeListModel) {
        String recipe = JOptionPane.showInputDialog("Enter a new recipe");
        recipeListModel.addRecipe(new Recipe(recipeListModel.getSize(), recipe));
    }

    public void editRecipeName(RecipeListModel recipeListModel, RecipePanel recipePanel) {
        String recipe = JOptionPane.showInputDialog("Enter the name the recipe should be renamed to");

        recipeListModel.updateRecipe(recipeListModel.getElementAt(recipePanel.getRecipeList().getSelectedIndex()), recipe);
    }

    public void removeRecipe(RecipeListModel recipeListModel, RecipePanel recipePanel) {
        int confirmOption = JOptionPane.showConfirmDialog(null, "Are you sure you want to remove this recipe?", "Remove recipe", JOptionPane.YES_NO_OPTION);

        if (confirmOption == JOptionPane.YES_OPTION) {
            recipeListModel.removeRecipe(recipePanel.getRecipeList().getSelectedIndex());
        }
    }
}
