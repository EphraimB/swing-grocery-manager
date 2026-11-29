package controller;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.Meals;
import model.MealsListModel;
import view.MealManagement;
import view.MealsPanel;

public class MealController {

    private final String addBtnString1 = "Add meal";
    private final String editBtnString1 = "Rename meal";
    private final String removeBtnString1 = "Yes, sir!";

    private final String btnString2 = "fuggedaboudit";

    public MealController(
            MealManagement mealManagement,
            MealsListModel mealsListModel,
            MealsPanel mealsPanel
    ) {
        mealManagement.getAddMealButton().addActionListener(e -> {
            addMeal(mealsListModel, mealsPanel);
        });

        mealManagement.getRemoveMealButton().addActionListener(e -> {
            removeMeal(mealsListModel, mealsPanel);
        });

        mealManagement.getEditMealButton().addActionListener(e -> {
            editMealName(mealsListModel, mealsPanel);
        });

        mealsPanel.getMealList().addListSelectionListener(e -> {
            if (mealsPanel.getMealList().getSelectedIndex() >= 0) {
                mealManagement.getRemoveMealButton().setEnabled(true);
                mealManagement.getEditMealButton().setEnabled(true);
            } else {
                mealManagement.getRemoveMealButton().setEnabled(false);
                mealManagement.getEditMealButton().setEnabled(false);
            }
        });
    }

    public void addMeal(MealsListModel mealsListModel, MealsPanel mealsPanel) {
        JTextField addMealField = new JTextField(20);
        Object[] options = {addBtnString1, btnString2};

        JPanel addMealPanel = new JPanel();
        addMealPanel.setLayout(new BoxLayout(addMealPanel, BoxLayout.Y_AXIS));
        addMealPanel.add(new JLabel("Enter a new meal"));
        addMealPanel.add(addMealField);

        int result = JOptionPane.showOptionDialog(
                mealsPanel,
                addMealPanel,
                "Add meal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (result == 0) {
            String mealText = addMealField.getText();
            Meals meal = new Meals(mealsListModel.getSize(), mealText);

            mealsListModel.addMeal(meal);
        }
    }

    public void editMealName(MealsListModel mealListModel, MealsPanel mealPanel) {
        JTextField editMealField = new JTextField(20);
        Object[] options = {editBtnString1, btnString2};

        JPanel editMealPanel = new JPanel();
        editMealPanel.setLayout(new BoxLayout(editMealPanel, BoxLayout.Y_AXIS));
        editMealPanel.add(new JLabel("Enter a meal to rename it to"));
        editMealPanel.add(editMealField);

        int result = JOptionPane.showOptionDialog(
                mealPanel,
                editMealPanel,
                "Edit meal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (result == 0) {
            String meal = editMealField.getText();
            mealListModel.updateMeal(mealListModel.getElementAt(mealPanel.getMealList().getSelectedIndex()), meal);
        }
    }

    public void removeMeal(MealsListModel mealListModel, MealsPanel mealPanel) {
        Object[] options = {removeBtnString1, btnString2};

        int confirmOption = JOptionPane.showOptionDialog(
                mealPanel,
                "Are you sure you want to remove this meal?",
                "Remove meal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                options,
                options[0]
        );

        if (confirmOption == JOptionPane.YES_OPTION) {
            mealListModel.removeMeal(mealPanel.getMealList().getSelectedIndex());
        }
    }
}
