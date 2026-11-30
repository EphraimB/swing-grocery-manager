package controller;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JTable;

import model.Groceries;
import model.GroceriesTableModel;
import view.GroceriesManagement;
import view.GroceriesPanel;
import view.NewGroceryDialog;

public class GroceriesController {

    private final String btnString1 = "Yes, sir!";
    private final String btnString2 = "fuggedaboudit";

    public GroceriesController(
            GroceriesManagement groceriesManagement,
            GroceriesTableModel groceriesTableModel,
            GroceriesPanel groceriesPanel
    ) {
        groceriesManagement.getAddGroceriesButton().addActionListener(e -> {
            addGrocery(groceriesTableModel, groceriesPanel);
        });

        groceriesManagement.getRemoveGroceriesButton().addActionListener(e -> {
            removeGrocery(groceriesTableModel, groceriesPanel);
        });

        groceriesPanel.getGroceriesTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = groceriesPanel.getGroceriesTable().getSelectedRow();

                if (selectedRow != -1) {
                    groceriesManagement.getRemoveGroceriesButton().setEnabled(true);
                } else {
                    groceriesManagement.getRemoveGroceriesButton().setEnabled(false);
                }
            }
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

    public void removeGrocery(GroceriesTableModel groceriesTableModel, GroceriesPanel groceriesPanel) {
        Object[] options = {btnString1, btnString2};

        int confirmOption = JOptionPane.showOptionDialog(
                groceriesPanel,
                "Are you sure you want to remove this grocery?",
                "Remove grocery",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                options,
                options[0]
        );

        if (confirmOption == JOptionPane.YES_OPTION) {
            JTable table = groceriesPanel.getGroceriesTable();
            int selectedRow = table.getSelectedRow();

            if (selectedRow >= 0) {

                int modelRow = table.convertRowIndexToModel(selectedRow);

                int id = (int) groceriesTableModel.getValueAt(modelRow, 0);

                groceriesTableModel.removeGrocery(id);
            }
        }
    }
}
