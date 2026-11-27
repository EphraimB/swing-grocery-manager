package view;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import controller.IngredientsController;
import controller.RecipeController;
import javax.swing.JList;
import model.Ingredients;
import model.IngredientsTableModel;

/**
 *
 * IngredientsPanel.java
 *
 * Author: Ephraim Becker
 *
 * The ingredients table content
 */
public class IngredientsPanel extends JPanel {

    private final JTable ingredientsTable;

    public IngredientsPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Add a panel for the +/- buttons
        IngredientsManagement ingredientsManagement = new IngredientsManagement();
        add(ingredientsManagement, BorderLayout.NORTH);

        List<Ingredients> ingredients = new ArrayList<>();

        IngredientsTableModel ingredientsTableModel = new IngredientsTableModel(ingredients);
        ingredientsTable = new JTable(ingredientsTableModel);

        IngredientsController ingredientsController = new IngredientsController(ingredientsManagement, ingredientsTableModel, this);

        add(new JScrollPane(ingredientsTable), BorderLayout.CENTER);
    }

    public JTable getIngredientsTable() {
        return ingredientsTable;
    }
}
