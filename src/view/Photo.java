package view;

import java.awt.Dimension;
import java.awt.Image;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 *
 * Photo.java
 *
 * Author: Ephraim Becker
 *
 * Adds a photo
 */
public class Photo extends JLabel {

    /**
     * Loads the photo from the image path and displays it
     *
     * @param imagePath The photo to load
     */
    public Photo(String imagePath) {
        try {
            // Reads the image
            Image img = ImageIO.read(
                    getClass().getResource(imagePath)
            );

            // Sets the icon
            setIcon(new ImageIcon(
                    getClass().getResource(imagePath)));

            // Sets the size to the image dimensions
            setPreferredSize(new Dimension(
                    img.getWidth(null),
                    img.getHeight(null)
            ));

        } catch (Exception ex) {
            // Prints out the error to the console
            System.out.println(ex);
        }
    }
}
