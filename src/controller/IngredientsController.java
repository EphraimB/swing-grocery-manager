package controller;

import java.util.List;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import model.Groceries;
import model.Ingredients;
import model.IngredientsTableModel;
import model.Recipe;
import view.IngredientsManagement;
import view.IngredientsPanel;
import view.NewIngredientDialog;

public class IngredientsController {

    private final String btnString1 = "Yes, sir!";
    private final String btnString2 = "fuggedaboudit";

    public IngredientsController(
            IngredientsManagement ingredientsManagement,
            IngredientsTableModel ingredientsTableModel,
            IngredientsPanel ingredientsPanel,
            JList<Recipe> recipeList,
            List<Groceries> groceriesList
    ) {
        recipeList.addListSelectionListener(e -> {
            if (recipeList.getSelectedIndex() >= 0) {
                ingredientsTableModel.filterByRecipe(recipeList.getSelectedIndex());
                ingredientsPanel.showIngredients();
            } else {
                ingredientsPanel.showPlaceholder();
            }
        });

        ingredientsManagement.getAddIngredientsButton().addActionListener(e -> {
            addIngredient(ingredientsTableModel, ingredientsPanel, recipeList.getSelectedIndex(), groceriesList);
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

    public void addIngredient(
            IngredientsTableModel ingredientsTableModel,
            IngredientsPanel ingredientsPanel,
            int selectedRecipe,
            List<Groceries> groceriesList
    ) {
        NewIngredientDialog newIngredientDialog = new NewIngredientDialog(ingredientsPanel, groceriesList);

        int result = newIngredientDialog.showDialog(ingredientsPanel);

        if (result == JOptionPane.OK_OPTION) {
            ingredientsTableModel.addIngredient(
                    new Ingredients(
                            0,
                            selectedRecipe,
                            newIngredientDialog.getIngredient(),
                            newIngredientDialog.getQuantity(),
                            newIngredientDialog.getUnit()
                    )
            );
            ingredientsTableModel.filterByRecipe(selectedRecipe);
        }
    }

    public void removeIngredient(IngredientsTableModel ingredientsTableModel, IngredientsPanel ingredientsPanel) {
        Object[] options = {btnString1, btnString2};

        int confirmOption = JOptionPane.showOptionDialog(
                ingredientsPanel,
                "Are you sure you want to remove this ingredient?",
                "Remove ingredient",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                options,
                options[0]
        );

        if (confirmOption == JOptionPane.YES_OPTION) {
            JTable table = ingredientsPanel.getIngredientsTable();

            int selectedRow = table.getSelectedRow();

            if (selectedRow >= 0) {

                int modelRow = table.convertRowIndexToModel(selectedRow);

                int id = (int) ingredientsTableModel.getValueAt(modelRow, 0);

                ingredientsTableModel.removeIngredient(id);
            }
        }
    }
}
