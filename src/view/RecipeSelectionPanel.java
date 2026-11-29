package view;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;

import model.Recipe;
import model.RecipeListModel;
import utils.AppFonts;

public class RecipeSelectionPanel extends JPanel {

    public RecipeSelectionPanel(RecipeListModel recipeListModel) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("1. Select a recipe");
        title.setFont(AppFonts.text(50f));
        add(title, BorderLayout.NORTH);

        JList<Recipe> recipeList = new JList<>(recipeListModel);
        recipeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        recipeList.setFont(AppFonts.text(30f));
        add(recipeList, BorderLayout.CENTER);
    }
}
