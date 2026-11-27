package controller;

import javax.swing.JOptionPane;

import model.Ingredients;
import model.IngredientsTableModel;
import model.Unit;
import view.IngredientsManagement;
import view.IngredientsPanel;

public class IngredientsController {

    public IngredientsController(IngredientsManagement ingredientsManagement, IngredientsTableModel ingredientsTableModel, IngredientsPanel ingredientsPanel) {
        ingredientsManagement.getAddIngredientsButton().addActionListener(e -> {
            addIngredient(ingredientsTableModel);
        });
    }

    public void addIngredient(IngredientsTableModel ingredientsTableModel) {
        String ingredient = JOptionPane.showInputDialog("Enter a new ingredient");
        ingredientsTableModel.addIngredient(new Ingredients(1, 1, ingredient, 1, Unit.cups));
    }
}
