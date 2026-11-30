package view;

import controller.IngredientsController;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultCellEditor;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import model.Groceries;
import model.Ingredients;
import model.IngredientsTableModel;
import model.Recipe;
import model.Unit;
import utils.AppFonts;

/**
 *
 * IngredientsPanel.java
 *
 * Author: Ephraim Becker
 *
 * The ingredients table content
 */
public class IngredientsPanel extends JPanel {

    // Class fields
    private final CardLayout cardLayout = new CardLayout();
    private final JTable ingredientsTable;
    private final JPanel contentPanel;

    public IngredientsPanel(JList<Recipe> recipeList, List<Groceries> groceriesList) {
        // Set to a border layout
        setLayout(new BorderLayout());

        // Adds a new card layout
        contentPanel = new JPanel(cardLayout);

        // Adds a new JPanel for the content
        JPanel ingredientsContent = new JPanel(new BorderLayout());

        // Add a panel for the +/- buttons
        IngredientsManagement ingredientsManagement = new IngredientsManagement();

        // Initialize the ingredients with an empty ArrayList
        List<Ingredients> ingredients = new ArrayList<>();

        // Initialize the table model
        IngredientsTableModel ingredientsTableModel = new IngredientsTableModel(ingredients);

        // Create the JTable with the initialized table model
        ingredientsTable = new JTable(ingredientsTableModel);

        // Adds a new unit combo box
        JComboBox<Unit> unitComboBox = new JComboBox<>(Unit.values());

        // Sets the unit combo box on the unit column
        ingredientsTable.getColumnModel()
                .getColumn(4)
                .setCellEditor(new DefaultCellEditor(unitComboBox));

        // Sets the ingredients combo box
        DefaultComboBoxModel<Groceries> groceriesComboBoxModel
                = new DefaultComboBoxModel<>(groceriesList.toArray(Groceries[]::new));

        JComboBox<Groceries> groceriesComboBox = new JComboBox<>(groceriesComboBoxModel);

        // Sets the unit combo box on the unit column
        ingredientsTable.getColumnModel()
                .getColumn(2)
                .setCellEditor(new DefaultCellEditor(groceriesComboBox));

        // Sets the font to my handwriting
        ingredientsTable.setFont(AppFonts.text(30f));

        // Hide the ID and Recipe ID column (model column 0 and 1)
        for (int i = 1; i >= 0; i--) {
            ingredientsTable.removeColumn(
                    ingredientsTable.getColumnModel().getColumn(i)
            );
        }

        // Adds the table to the ScrollPane and then the content
        ingredientsContent.add(
                new JScrollPane(ingredientsTable),
                BorderLayout.CENTER
        );

        // Adds the buttons to the content
        ingredientsContent.add(ingredientsManagement, BorderLayout.NORTH);

        // Initializes the controller
        IngredientsController ingredientsController = new IngredientsController(
                ingredientsManagement,
                ingredientsTableModel,
                this,
                recipeList,
                groceriesList
        );

        // Adds the placeholder and content to the content panel
        contentPanel.add(new IngredientsPlaceholder(), "placeholder");
        contentPanel.add(ingredientsContent, "ingredients");

        // Adds the content panel to the layout
        add(contentPanel, BorderLayout.CENTER);

        // Initially show the placeholder
        cardLayout.show(contentPanel, "placeholder");
    }

    // Expose the fields
    public void showIngredients() {
        cardLayout.show(contentPanel, "ingredients");
    }

    public void showPlaceholder() {
        cardLayout.show(contentPanel, "placeholder");
    }

    public JTable getIngredientsTable() {
        return ingredientsTable;
    }
}
