package controller;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import model.Recipe;
import model.RecipeListModel;

public class RecipeController {

    public RecipeController(JButton button, RecipeListModel recipeListModel) {
        button.addActionListener(event -> {
            addRecipe(recipeListModel);
        });
    }

    public void addRecipe(RecipeListModel recipeListModel) {
        String recipe = JOptionPane.showInputDialog("Enter a new recipe");
        recipeListModel.addRecipe(new Recipe(0, recipe));
    }
}
