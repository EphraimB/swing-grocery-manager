package view;

import controller.IngredientsController;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import model.Ingredients;
import model.IngredientsTableModel;
import model.Recipe;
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

    private final CardLayout cardLayout = new CardLayout();
    private final JTable ingredientsTable;
    private final JPanel contentPanel;

    public IngredientsPanel(JList<Recipe> recipeList) {
        setLayout(new BorderLayout());

        contentPanel = new JPanel(cardLayout);

        JPanel ingredientsContent = new JPanel(new BorderLayout());

        // Add a panel for the +/- buttons
        IngredientsManagement ingredientsManagement = new IngredientsManagement();

        List<Ingredients> ingredients = new ArrayList<>();

        IngredientsTableModel ingredientsTableModel = new IngredientsTableModel(ingredients);

        ingredientsTable = new JTable(ingredientsTableModel);
        ingredientsTable.setFont(AppFonts.text(30f));

        // Hide the ID and Recipe ID column (model column 0 and 1)
        for (int i = 1; i >= 0; i--) {
            ingredientsTable.removeColumn(
                    ingredientsTable.getColumnModel().getColumn(i)
            );
        }

        ingredientsContent.add(
                new JScrollPane(ingredientsTable),
                BorderLayout.CENTER
        );

        contentPanel.add(ingredientsManagement, "ingredients");

        ingredientsContent.add(ingredientsManagement, BorderLayout.NORTH);

        IngredientsController ingredientsController = new IngredientsController(
                ingredientsManagement,
                ingredientsTableModel,
                this,
                recipeList
        );

        contentPanel.add(new IngredientsPlaceholder(), "placeholder");
        contentPanel.add(ingredientsContent, "ingredients");

        add(contentPanel, BorderLayout.CENTER);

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
