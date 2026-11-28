package view;

import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import utils.AppFonts;

/**
 *
 * Header.java
 *
 * Author: Ephraim Becker
 *
 * The header which shows the title and subtitle
 */
public class Header extends JPanel {

    public Header() {
        // Sets the layout from top to bottom
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Makes the title
        JLabel title = new JLabel("Grocery manager");

        // Sets the font to my custom handwriting font
        title.setFont(AppFonts.regular(60f));

        // Horizontally centers the font
        title.setHorizontalAlignment(SwingConstants.CENTER);

        // Sets the maximum size of the font so the horizontal align can work
        title.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, title.getPreferredSize().height)
        );

        // Adds the title
        add(title);

        // Makes the subtitle
        JLabel subtitle = new JLabel("Helping people with executive functioning challenges create shopping lists");

        // Sets the font to my custom handwriting font
        subtitle.setFont(AppFonts.text(40f));

        // Horizontally centers the font
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        // Sets the maximum size of the font so the horizontal align can work
        subtitle.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, subtitle.getPreferredSize().height)
        );

        // Adds the subtitle
        add(subtitle);
    }
}
