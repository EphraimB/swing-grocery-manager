package view;

import java.awt.Component;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import utils.AppFonts;

/**
 *
 * IngredientsPlaceholder.java
 *
 * Author: Ephraim Becker
 *
 * The ingredients placeholder
 */
public class IngredientsPlaceholder extends JPanel {

    public IngredientsPlaceholder() {
        // Sets the layout to a BoxLayout where it goes from top to bottom
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Initializes the drawing trace of my hand
        Photo handPhoto = new Photo("/img/hand.png");

        // Horizontally centers it
        handPhoto.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Initializes the text
        JLabel textLabel = new JLabel("Uhhh... You need to pick a recipe first!");

        // Adds my handwriting to the text
        textLabel.setFont(AppFonts.text(40f));

        // Horizontally centers it
        textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Adds the components with space in between the 2
        add(Box.createVerticalGlue());
        add(handPhoto);
        add(Box.createVerticalStrut(15));
        add(textLabel);
        add(Box.createVerticalGlue());
    }
}
