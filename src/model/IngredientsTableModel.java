package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class IngredientsTableModel extends AbstractTableModel {

    private int id = 1;

    // Class fields
    private final String[] columnNames = {
        "id", "Recipe id", "Ingredients", "Quantity", "Units"
    };

    private List<Ingredients> allIngredients = new ArrayList<>();
    private final List<Ingredients> ingredients = new ArrayList<>();

    public IngredientsTableModel(List<Ingredients> ingredients) {
        // Sets the ingredients to a copy of the ingredients
        this.allIngredients = copyIngredients(ingredients);

    }

    public void filterByRecipe(int recipeId) {
        // Clears currently displayed ingredients
        ingredients.clear();

        // Loops through all ingredients
        for (Ingredients ingredient : allIngredients) {
            // Checks whether the ingredient belongs to the selected recipe
            if (ingredient.getRecipeId() == recipeId) {

                // Adds matching ingredient to the displayed list
                ingredients.add(ingredient);
            }
        }

        // Updates the JTable
        fireTableDataChanged();
    }

    private static List<Ingredients> copyIngredients(List<Ingredients> ingredients) {
        // Initializes an ArrayList with a size of the capacity of the ingredients
        List<Ingredients> copy = new ArrayList<>(ingredients.size());

        // Loops through the ingredients
        for (Ingredients ingredient : ingredients) {
            // Adds the initialized ingredients model to the list of ingredients
            copy.add(new Ingredients(ingredient.getId(), ingredient.getRecipeId(), ingredient.getIngredient(), ingredient.getQuantity(), ingredient.getUnit()
            ));
        }

        // Returns the copied list of ingredients
        return copy;
    }

    @Override
    public int getRowCount() {
        return ingredients.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int row, int col) {
        Ingredients ingredientsModel = ingredients.get(row);

        // Returns the correct column accordingly
        return switch (col) {
            case 0 ->
                ingredientsModel.getId();
            case 1 ->
                ingredientsModel.getRecipeId();
            case 2 ->
                ingredientsModel.getIngredient();
            case 3 ->
                ingredientsModel.getQuantity();
            case 4 ->
                ingredientsModel.getUnit();
            default ->
                null;
        };
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        Ingredients ingredientsModel = ingredients.get(row);

        // Sets the values of the columns accordingly to the column value
        switch (col) {
            case 1 ->
                ingredientsModel.setRecipeId((int) value);
            case 2 ->
                ingredientsModel.setIngredient(value.toString());
            case 3 ->
                ingredientsModel.setQuantity(Double.parseDouble(value.toString()));
            case 4 ->
                ingredientsModel.setUnit((Unit) value);
        }

        // Updates the table cells
        fireTableCellUpdated(row, col);
    }

    @Override
    public String getColumnName(int column) {
        // Returns the column names
        return columnNames[column];
    }

    @Override
    public Class<?> getColumnClass(int column) {
        return switch (column) {
            case 0 ->
                Integer.class;
            case 1 ->
                Integer.class;
            case 2 ->
                String.class;
            case 3 ->
                Double.class;
            case 4 ->
                Unit.class;
            default ->
                Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        // Makes every column except the first one editable
        return col > 1;
    }

    /**
     * Adds an ingredient to the model
     *
     * @param ingredient The ingredient model
     */
    public void addIngredient(Ingredients ingredient) {
        ingredient.setId(id++);
        allIngredients.add(ingredient);

        // fireTableRowsInserted(
        //         allIngredients.size() - 1,
        //         allIngredients.size() - 1
        // );
    }

    public void removeIngredient(int id) {
        allIngredients.remove(id);

        for (int i = 0; i < ingredients.size(); i++) {
            if (i == id) {
                allIngredients.remove(allIngredients.get(i));
            }
        }
    }
}
