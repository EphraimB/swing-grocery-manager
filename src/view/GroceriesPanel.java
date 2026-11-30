package view;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JTable;

import model.Groceries;
import model.GroceriesTableModel;

public class GroceriesPanel extends JPanel {

    JTable groceriesTable;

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
        add(groceriesTable, BorderLayout.CENTER);
    }
}
