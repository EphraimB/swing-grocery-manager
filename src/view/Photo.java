package view;

import java.awt.Dimension;
import java.awt.Image;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Photo extends JLabel {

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
