package view;

import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import utils.AppFonts;

public class IngredientsPlaceholder extends JLabel {

    public IngredientsPlaceholder() {
        super("Uhhh... You need to pick a recipe first!");

        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));

        // Sets the font to my custom handwriting font
        setFont(AppFonts.text(40f));

        // Horizontally centers the font
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
    }
}
