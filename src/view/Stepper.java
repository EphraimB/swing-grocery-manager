package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import utils.AppFonts;

/**
 *
 * Stepper.java
 *
 * Author: Ephraim Becker
 *
 * The tabs
 */
public class Stepper extends JTabbedPane {

    private String recipes = "Recipes";

    public Stepper() {
        // Initialize the panels
        SplitPane splitPane = new SplitPane(this);
        MealsPanel mealsPanel = new MealsPanel();

        setFont(AppFonts.text(40f));

        // Adds a recipes tab with the master-detail split view displaying the recipes and its ingredients
        addTab(recipes, splitPane);
        setTabComponentAt(0, createRecipeTab(0));

        // Adds a meals tab with a list
        addTab("Meals", mealsPanel);

        // Adds a meal plan tab which contains a JTable
        addTab("Meal Plan", new JPanel());
    }

    /**
     * Creates a custom recipe tab with a recipe count badge
     *
     * @param count The total recipe count
     *
     * @return The customized recipe tab
     */
    private JPanel createRecipeTab(int count) {
        JPanel tab = new JPanel(new GridBagLayout());
        tab.setOpaque(false);

        JLabel title = new JLabel("Recipes");
        title.setFont(AppFonts.text(30f));
        title.setVerticalAlignment(SwingConstants.CENTER);

        JLabel badge = new JLabel(String.valueOf(count));
        badge.setForeground(Color.WHITE);
        badge.setBackground(Color.RED);
        badge.setOpaque(true);
        badge.setFont(AppFonts.text(25f));
        badge.setVerticalAlignment(SwingConstants.CENTER);
        badge.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));

        tab.add(title);

        if (count > 0) {
            tab.add(badge);
        }

        tab.setPreferredSize(new Dimension(
                tab.getPreferredSize().width,
                40
        ));

        tab.setMinimumSize(new Dimension(
                tab.getPreferredSize().width,
                40
        ));

        return tab;
    }

    public void setRecipeBadge(int recipeCount) {
        setTabComponentAt(0, createRecipeTab(recipeCount));
    }
}
