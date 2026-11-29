package controller;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.Recipe;
import model.RecipeListModel;
import utils.AppFonts;
import view.RecipeManagement;
import view.RecipePanel;
import view.Stepper;

public class RecipeController {

    private final String addBtnString1 = "Add recipe";
    private final String editBtnString1 = "Rename recipe";
    private final String removeBtnString1 = "Yes, sir!";

    private final String btnString2 = "fuggedaboudit";

    public RecipeController(
            RecipeManagement recipeManagement,
            RecipeListModel recipeListModel,
            RecipePanel recipePanel,
            Stepper stepper
    ) {
        recipeManagement.getAddRecipeButton().addActionListener(e -> {
            addRecipe(recipeListModel, recipePanel, stepper);
        });

        recipeManagement.getRemoveRecipeButton().addActionListener(e -> {
            removeRecipe(recipeListModel, recipePanel, stepper);
        });

        recipeManagement.getEditRecipeButton().addActionListener(e -> {
            editRecipeName(recipeListModel, recipePanel);
        });

        recipePanel.getRecipeList().addListSelectionListener(e -> {
            if (recipePanel.getRecipeList().getSelectedIndex() >= 0) {
                recipeManagement.getRemoveRecipeButton().setEnabled(true);
                recipeManagement.getEditRecipeButton().setEnabled(true);
            } else {
                recipeManagement.getRemoveRecipeButton().setEnabled(false);
                recipeManagement.getEditRecipeButton().setEnabled(false);
            }
        });
    }

    public void addRecipe(RecipeListModel recipeListModel, RecipePanel recipePanel, Stepper stepper) {
        JTextField addRecipeField = new JTextField(20);

        Object[] options = {addBtnString1, btnString2};

        JPanel addRecipePanel = new JPanel();
        addRecipePanel.setLayout(new BoxLayout(addRecipePanel, BoxLayout.Y_AXIS));

        JLabel newRecipeLabel = new JLabel("Enter a new recipe");
        newRecipeLabel.setFont(AppFonts.text(40f));
        addRecipePanel.add(newRecipeLabel);

        addRecipePanel.add(addRecipeField);

        int result = JOptionPane.showOptionDialog(
                recipePanel,
                addRecipePanel,
                "Add recipe",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (result == 0) {
            String recipe = addRecipeField.getText();
            recipeListModel.addRecipe(new Recipe(recipeListModel.getSize(), recipe));

            stepper.setRecipeBadge(recipeListModel.getSize());
        }
    }

    public void editRecipeName(RecipeListModel recipeListModel, RecipePanel recipePanel) {
        JTextField editRecipeField = new JTextField(20);
        Object[] options = {editBtnString1, btnString2};

        JPanel editRecipePanel = new JPanel();
        editRecipePanel.setLayout(new BoxLayout(editRecipePanel, BoxLayout.Y_AXIS));

        JLabel editRecipeLabel = new JLabel("Enter a recipe to rename it to");
        editRecipePanel.add(editRecipeLabel);
        editRecipeLabel.setFont(AppFonts.text(40f));

        editRecipePanel.add(editRecipeField);

        int result = JOptionPane.showOptionDialog(
                recipePanel,
                editRecipePanel,
                "Edit recipe",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (result == 0) {
            String recipe = editRecipeField.getText();
            recipeListModel.updateRecipe(recipeListModel.getElementAt(recipePanel.getRecipeList().getSelectedIndex()), recipe);
        }
    }

    public void removeRecipe(RecipeListModel recipeListModel, RecipePanel recipePanel, Stepper stepper) {
        Object[] options = {removeBtnString1, btnString2};

        int confirmOption = JOptionPane.showOptionDialog(
                recipePanel,
                "Are you sure you want to remove this recipe?",
                "Remove recipe",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                options,
                options[0]
        );

        if (confirmOption == JOptionPane.YES_OPTION) {
            recipeListModel.removeRecipe(recipePanel.getRecipeList().getSelectedIndex());

            stepper.setRecipeBadge(recipeListModel.getSize());
        }
    }
}
