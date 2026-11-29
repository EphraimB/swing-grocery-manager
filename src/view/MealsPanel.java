package view;

import controller.MealController;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import model.Meals;
import model.MealsListModel;
import utils.AppFonts;

/**
 *
 * MealPanel.java
 *
 * Author: Ephraim Becker
 *
 * The panel for the meals
 */
public class MealsPanel extends JPanel {

    // Class field
    JList<Meals> mealList;

    public MealsPanel() {
        // Set to a Border Layout
        setLayout(new BorderLayout());

        // Add a panel for the add/edit/remove buttons
        MealManagement mealManagement = new MealManagement();
        add(mealManagement, BorderLayout.NORTH);

        // Initialize the recipe list model
        MealsListModel mealsListModel = new MealsListModel(new ArrayList<>());

        // Create a new JList with the recipe list model
        mealList = new JList<>(mealsListModel);

        // Apply my handwriting
        mealList.setFont(AppFonts.text(30f));

        // Style the list in a grid
        mealList.setLayoutOrientation(JList.HORIZONTAL_WRAP);
        mealList.setVisibleRowCount(0);

        // Make the cells bigger
        mealList.setFixedCellWidth(150);
        mealList.setFixedCellHeight(100);

        // Put borders around the cells
        mealList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

                return label;
            }
        });

        // Initialize the controller
        MealController mealController = new MealController(mealManagement, mealsListModel, this);

        // Only allow one selection at a time
        mealList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Adds the list to the JPanel
        add(new JScrollPane(mealList), BorderLayout.CENTER);
    }

    // Expose the meal list
    public JList<Meals> getMealList() {
        return mealList;
    }
}
