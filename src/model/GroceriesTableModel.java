package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class GroceriesTableModel extends AbstractTableModel {

    // Initialize id to 1
    private int id = 1;

    // Initialize the column names for the table
    private final String[] columnNames = {
        "Id", "Grocery", "Category", "Unit"
    };

    private final List<Groceries> groceries = new ArrayList<>();

    public GroceriesTableModel(List<Groceries> groceries) {
        this.groceries.addAll(groceries);
    }

    @Override
    public int getRowCount() {
        return groceries.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        // Returns the column names
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int row, int col) {
        // Gets the row of the meal plan
        Groceries grocery = groceries.get(row);

        // Returns the correct column accordingly
        return switch (col) {
            case 0 ->
                grocery.getId();
            case 1 ->
                grocery.getGrocery();
            case 2 ->
                grocery.getCategory();
            case 3 ->
                grocery.getUnit();
            default ->
                null;
        };
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        Groceries grocery = groceries.get(row);

        // Sets the values of the columns accordingly to the column value
        switch (col) {
            case 1 ->
                grocery.setId((int) value);
            case 2 ->
                grocery.setGrocery(value.toString());
            case 3 ->
                grocery.setCategory(value.toString());
            case 4 ->
                grocery.setUnit((Unit) value);
        }

        // Updates the table cells
        fireTableCellUpdated(row, col);
    }

    @Override
    public Class<?> getColumnClass(int column) {
        return switch (column) {
            case 0 ->
                Integer.class;
            case 1 ->
                String.class;
            case 2 ->
                String.class;
            case 3 ->
                Unit.class;
            default ->
                Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        // Makes every column except the first one editable
        return col > 0;
    }

    /**
     * Adds an grocery to the model
     *
     * @param grocery The grocery model
     */
    public void addGrocery(Groceries grocery) {
        // Sets the id to be auto incrementing
        grocery.setId(id++);

        // Adds the ingredient to the allIngredients ArrayList
        groceries.add(grocery);
    }

    /**
     * Removes the grocery at the id
     *
     * @param id The id to remove the grocery
     */
    public void removeIngredient(int id) {
        // Removes the ingredient at the id at both the regular and filtered ArrayList
        groceries.removeIf(grocery -> grocery.getId() == id);
    }
}
