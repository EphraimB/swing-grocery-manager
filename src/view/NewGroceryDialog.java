package view;

import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Unit;

public class NewGroceryDialog extends JPanel {
// Initialize the components

    private final JTextField groceryField, categoryField;
    private final JComboBox<Unit> unitComboBox;

    // Initialize the custom buttons text
    private final String btnString1 = "Add Grocery";
    private final String btnString2 = "fuggedaboudit";

    public NewGroceryDialog(GroceriesPanel groceriesPanel) {
        // Makes the JPanel into a grid layout of 3 rows and 2 columns
        super(new GridLayout(3, 2));

        // Initializes the components needed for the dialog
        groceryField = new JTextField();
        categoryField = new JTextField();
        unitComboBox = new JComboBox<>(Unit.values());

        // Adds them
        add(new JLabel("Grocery:"));
        add(groceryField);

        add(new JLabel("Category:"));
        add(categoryField);

        add(new JLabel("Unit:"));
        add(unitComboBox);
    }

    /**
     * Shows the dialog
     *
     * @param parent The parent component
     *
     * @return An integer of the buttons that the user pressed
     */
    public int showDialog(Component parent) {
        //Create an array specifying the number of dialog buttons and their text.
        Object[] options = {btnString1, btnString2};

        // Returns the dialog
        return JOptionPane.showOptionDialog(
                parent,
                this,
                "Add Grocery",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );
    }

    // Exposes the fields
    public String getGrocery() {
        return groceryField.getText();
    }

    public String getCategory() {
        return categoryField.getText();
    }

    public Unit getUnit() {
        return (Unit) unitComboBox.getSelectedItem();
    }
}
