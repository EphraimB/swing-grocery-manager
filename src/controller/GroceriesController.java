package controller;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Groceries;
import model.GroceriesTableModel;
import model.Unit;
import view.GroceriesManagement;
import view.GroceriesPanel;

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
    }

    public void addGrocery(GroceriesTableModel groceriesTableModel, GroceriesPanel groceriesPanel) {
        JTextField addGroceryField = new JTextField(20);
        Object[] options = {btnString1, btnString2};

        JPanel addGroceriesPanel = new JPanel();
        addGroceriesPanel.setLayout(new BoxLayout(addGroceriesPanel, BoxLayout.Y_AXIS));
        addGroceriesPanel.add(new JLabel("Enter a new grocery"));
        addGroceriesPanel.add(addGroceryField);

        int result = JOptionPane.showOptionDialog(
                groceriesPanel,
                addGroceriesPanel,
                "Add grocery",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (result == 0) {
            String groceryText = addGroceryField.getText();
            Groceries grocery = new Groceries(groceriesTableModel.getRowCount(), groceryText, "Test", Unit.cups);

            groceriesTableModel.addGrocery(grocery);
        }
    }
}
