package controller;

import javax.swing.JOptionPane;

import model.Groceries;
import model.GroceriesTableModel;
import view.GroceriesManagement;
import view.GroceriesPanel;
import view.NewGroceryDialog;

public class GroceriesController {

    public GroceriesController(
            GroceriesManagement groceriesManagement,
            GroceriesTableModel groceriesTableModel,
            GroceriesPanel groceriesPanel
    ) {
        groceriesManagement.getAddGroceriesButton().addActionListener(e -> {
            addGrocery(groceriesTableModel, groceriesPanel);
        });
    }

    public void addGrocery(GroceriesTableModel groceriesTableModel, GroceriesPanel groceriesPanel) {
        NewGroceryDialog newGroceryDialog = new NewGroceryDialog(groceriesPanel);

        int result = newGroceryDialog.showDialog(groceriesPanel);

        if (result == JOptionPane.OK_OPTION) {
            groceriesTableModel.addGrocery(
                    new Groceries(
                            0,
                            newGroceryDialog.getGrocery(),
                            newGroceryDialog.getCategory(),
                            newGroceryDialog.getUnit()
                    )
            );
        }
    }
}
