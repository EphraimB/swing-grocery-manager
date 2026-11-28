package controller;

import javax.swing.JOptionPane;

import model.Ingredients;
import model.IngredientsTableModel;
import view.IngredientsManagement;
import view.IngredientsPanel;
import view.NewIngredientDialog;

public class IngredientsController {

    public IngredientsController(IngredientsManagement ingredientsManagement, IngredientsTableModel ingredientsTableModel, IngredientsPanel ingredientsPanel) {
        ingredientsManagement.getAddIngredientsButton().addActionListener(e -> {
            addIngredient(ingredientsTableModel, ingredientsPanel);
        });

        ingredientsManagement.getRemoveIngredientsButton().addActionListener(e -> {
            removeIngredient(ingredientsTableModel, ingredientsPanel);
        });

        ingredientsPanel.getIngredientsTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = ingredientsPanel.getIngredientsTable().getSelectedRow();

                if (selectedRow != -1) {
                    ingredientsManagement.getRemoveIngredientsButton().setEnabled(true);
                } else {
                    ingredientsManagement.getRemoveIngredientsButton().setEnabled(false);
                }
            }
        });
    }

    public void addIngredient(IngredientsTableModel ingredientsTableModel, IngredientsPanel ingredientsPanel) {
        NewIngredientDialog newIngredientDialog = new NewIngredientDialog(ingredientsPanel);

        int result = newIngredientDialog.showDialog(ingredientsPanel);

        if (result == JOptionPane.OK_OPTION) {
            ingredientsTableModel.addIngredient(
                    new Ingredients(
                            0,
                            1,
                            newIngredientDialog.getIngredient(),
                            newIngredientDialog.getQuantity(),
                            newIngredientDialog.getUnit()
                    )
            );
        }
    }

    public void removeIngredient(IngredientsTableModel ingredientsTableModel, IngredientsPanel ingredientsPanel) {
        int confirmOption = JOptionPane.showConfirmDialog(null, "Are you sure you want to remove this ingredient?", "Remove ingredient", JOptionPane.YES_NO_OPTION);

        if (confirmOption == JOptionPane.YES_OPTION) {
            ingredientsTableModel.removeIngredient(ingredientsPanel.getIngredientsTable().getSelectedRow());
        }
    }
}
