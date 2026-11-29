package view;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;

import model.Meals;
import model.MealsListModel;
import model.Recipe;
import utils.AppFonts;

public class MealsSelectionPanel extends JPanel {

    JList<Meals> mealList;

    public MealsSelectionPanel(MealsListModel mealsListModel) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("2. Select a meal to assign it to");
        title.setFont(AppFonts.text(50f));
        add(title, BorderLayout.NORTH);

        mealList = new JList<>(mealsListModel);
        mealList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        mealList.setFont(AppFonts.text(30f));
        add(mealList, BorderLayout.CENTER);
    }

    // Expose the recipe list
    public JList<Meals> getMealsList() {
        return mealList;
    }

    // Exposes the selected recipe id
    public int getSelectedMealId() {
        return mealList.getSelectedIndex();
    }
}
