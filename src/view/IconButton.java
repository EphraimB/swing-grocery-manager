package view;

import java.awt.Dimension;
import java.awt.Image;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 *
 * IconButton.java
 *
 * Author: Ephraim Becker
 *
 * Turns a JButton into an icon button
 */
public class IconButton extends JButton {

    /**
     * Constructor
     *
     * @param imagePath The path of the image file
     */
    public IconButton(String imagePath) {
        try {
            // Reads the image
            Image img = ImageIO.read(
                    getClass().getResource(imagePath)
            );

            // Sets the icon
            setIcon(new ImageIcon(img));

            // Sets the size to the image dimensions
            setPreferredSize(new Dimension(
                    img.getWidth(null),
                    img.getHeight(null)
            ));

        } catch (Exception ex) {
            // Prints out the error to the console
            System.out.println(ex);
        }

        // Removes the styling from the button
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
    }
}
