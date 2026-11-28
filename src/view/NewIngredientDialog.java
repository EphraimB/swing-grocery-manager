package view;

import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import model.Unit;

public class NewIngredientDialog extends JPanel {

    private final JTextField ingredientField;
    private final JSpinner quantitySpinner;
    private final JComboBox<Unit> unitComboBox;
    private final int result;

    public NewIngredientDialog(IngredientsPanel ingredientsPanel) {
        super(new GridLayout(3, 2));

        ingredientField = new JTextField();
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1.0, 0.0, 10000.0, 0.5));
        unitComboBox = new JComboBox<>(Unit.values());

        add(new JLabel("Ingredient:"));
        add(ingredientField);

        add(new JLabel("Quantity:"));
        add(quantitySpinner);

        add(new JLabel("Unit:"));
        add(unitComboBox);

        result = JOptionPane.showConfirmDialog(
                ingredientsPanel,
                this,
                "Add Ingredient",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
    }

    public String getIngredient() {
        return ingredientField.getText();
    }

    public double getQuantity() {
        return (double) quantitySpinner.getValue();
    }

    public Unit getUnit() {
        return (Unit) unitComboBox.getSelectedItem();
    }

    public int getResult() {
        return result;
    }
}
