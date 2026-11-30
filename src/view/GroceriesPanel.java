package view;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTable;

import controller.GroceriesController;
import javax.swing.JScrollPane;
import model.Groceries;
import model.GroceriesTableModel;
import model.Unit;

public class GroceriesPanel extends JPanel {

    private final JTable groceriesTable;

    public GroceriesPanel() {
        setLayout(new BorderLayout());

        // Add a panel for the +/- buttons
        GroceriesManagement groceriesManagement = new GroceriesManagement();
        add(groceriesManagement, BorderLayout.NORTH);

        // Initialize the ingredients with an empty ArrayList
        List<Groceries> groceries = new ArrayList<>();

        // Initialize the table model
        GroceriesTableModel ingredientsTableModel = new GroceriesTableModel(groceries);

        // Create the JTable with the initialized table model
        groceriesTable = new JTable(ingredientsTableModel);
        // Adds a new unit combo box
        JComboBox<Unit> unitComboBox = new JComboBox<>(Unit.values());

        // Sets the unit combo box on the unit column
        groceriesTable.getColumnModel()
                .getColumn(3)
                .setCellEditor(new DefaultCellEditor(unitComboBox));

        GroceriesController groceriesController = new GroceriesController(
                groceriesManagement,
                ingredientsTableModel,
                this);

        add(new JScrollPane(groceriesTable), BorderLayout.CENTER);
    }

    // Exposes the groceries JTable
    public JTable getGroceriesTable() {
        return groceriesTable;
    }
}
