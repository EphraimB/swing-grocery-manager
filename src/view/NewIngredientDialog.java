package view;

import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import model.Unit;

/**
 *
 * NewIngredientDialog.java
 *
 * Author: Ephraim Becker
 *
 * A custom dialog for adding an ingredient
 */
public class NewIngredientDialog extends JPanel {

    // Initialize the components
    private final JTextField ingredientField;
    private final JSpinner quantitySpinner;
    private final JComboBox<Unit> unitComboBox;

    // Initialize the custom buttons text
    private final String btnString1 = "Add Ingredient";
    private final String btnString2 = "fuggedaboudit";

    /**
     * Creates the dialog for adding an ingredient
     *
     * @param ingredientsPanel The ingredients panel
     */
    public NewIngredientDialog(IngredientsPanel ingredientsPanel) {
        // Makes the JPanel into a grid layout of 3 rows and 2 columns
        super(new GridLayout(3, 2));

        // Initializes the components needed for the dialog
        ingredientField = new JTextField();
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1.0, 0.0, 10000.0, 0.5));
        unitComboBox = new JComboBox<>(Unit.values());

        // Adds them
        add(new JLabel("Ingredient:"));
        add(ingredientField);

        add(new JLabel("Quantity:"));
        add(quantitySpinner);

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
                "Add Ingredient",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );
    }

    // Exposes the fields
    public String getIngredient() {
        return ingredientField.getText();
    }

    public double getQuantity() {
        return (double) quantitySpinner.getValue();
    }

    public Unit getUnit() {
        return (Unit) unitComboBox.getSelectedItem();
    }
}
