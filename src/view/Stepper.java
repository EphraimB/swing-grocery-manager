package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import model.Groceries;
import model.MealPlanTableModel;
import model.MealsListModel;
import model.RecipeListModel;
import utils.AppFonts;

/**
 *
 * Stepper.java
 *
 * Author: Ephraim Becker
 *
 * The tabs to divide the content
 */
public class Stepper extends JTabbedPane {

    private final DaysSelectionPanel daysSelectionPanel;

    public Stepper() {
        List<Groceries> groceriesList = new ArrayList<>();

        // Initialize the groceries panel
        GroceriesPanel groceriesPanel = new GroceriesPanel(groceriesList);

        // Initialize the recipe list model
        RecipeListModel recipeListModel = new RecipeListModel(new ArrayList<>());

        // Initialize the recipe list model
        MealsListModel mealsListModel = new MealsListModel(new ArrayList<>());

        // Initialize the meal plan table model
        MealPlanTableModel mealPlanTableModel = new MealPlanTableModel(new ArrayList<>());

        // Initialize the split pane
        SplitPane splitPane = new SplitPane(this, recipeListModel, groceriesList);

        // Initialize the meals panel
        MealsPanel mealsPanel = new MealsPanel(mealsListModel);

        // Initialize the days selection panel
        daysSelectionPanel = new DaysSelectionPanel();

        // Initialize the assign recipes master split pane
        AssignRecipesToDaysSplitPane assignRecipesToDaysSplitPane = new AssignRecipesToDaysSplitPane(recipeListModel, mealsListModel, mealPlanTableModel, daysSelectionPanel);

        // Initialize the Meal Plan panel
        MealPlanPanel mealPlanPanel = new MealPlanPanel(mealPlanTableModel);

        // Initialize the Shopping List panel
        ShoppingListPanel shoppingListPanel = new ShoppingListPanel();

        // Apply my handwriting
        setFont(AppFonts.text(40f));

        addTab("Groceries", groceriesPanel);

        // Adds a recipes tab with the master-detail split view displaying the recipes and its ingredients
        addTab("Recipes", splitPane);

        // Apply the customized tab
        setTabComponentAt(1, createRecipeTab(0, "Recipes"));

        // Adds a meals tab with a list
        addTab("Meals", mealsPanel);

        // Adds a meal plan tab which contains a JTable and buttons for managing it
        addTab("Assign Recipes", assignRecipesToDaysSplitPane);

        // Adds a Meal Plan tab with a JTable
        addTab("Meal Plan", mealPlanPanel);

        // Adds a Shopping List tab with a JList and JButton
        addTab("Shopping List", shoppingListPanel);
    }

    /**
     * Creates a custom recipe tab with a recipe count badge
     *
     * @param count The total recipe count
     *
     * @return The customized recipe tab
     */
    private JPanel createRecipeTab(int count, String name) {
        // Add a JPanel with a Grid Bag Layout
        JPanel tab = new JPanel(new GridBagLayout());

        // Turn on transparency
        tab.setOpaque(false);

        // Initialize the title
        JLabel title = new JLabel(name);

        // Apply my handwriting
        title.setFont(AppFonts.text(40f));

        // Center it vertically
        title.setVerticalAlignment(SwingConstants.BOTTOM);

        // Add the badge count JLabel
        JLabel badge = new JLabel(String.valueOf(count));

        // Set the colors
        badge.setForeground(Color.WHITE);
        badge.setBackground(Color.RED);

        // Set opaque
        badge.setOpaque(true);

        // Apply my handwriting
        badge.setFont(AppFonts.text(25f));

        // Center it vertically
        badge.setVerticalAlignment(SwingConstants.BOTTOM);

        // Creates an empty border
        badge.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));

        // Add the title to the tab
        tab.add(title);

        // Only add the badge if the recipe count is over 0
        if (count > 0) {
            tab.add(badge);
        }

        // Sets the preferred size on the tab
        tab.setPreferredSize(new Dimension(
                tab.getPreferredSize().width,
                40
        ));

        // Sets the minimum size on the tab
        tab.setMinimumSize(new Dimension(
                tab.getPreferredSize().width,
                40
        ));

        // Returns the tab
        return tab;
    }

    // Helper for updating the recipe badge count on the badge
    public void setRecipeBadge(int recipeCount) {
        setTabComponentAt(1, createRecipeTab(recipeCount, "Recipes"));
    }
}
