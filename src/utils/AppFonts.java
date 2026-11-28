package utils;

import java.awt.Font;
import java.io.File;

/**
 *
 * AppFonts.java
 *
 * Author: Ephraim Becker (AI generated)
 *
 * Loads custom application fonts.
 */
public class AppFonts {

    private static final Font HEADER_FONT;
    private static final Font TEXT_FONT;

    static {
        try {
            HEADER_FONT = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new File("fonts/Ephraimbecker-Regular.ttf")
            );

            TEXT_FONT = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new File("fonts/Ephraimbecker-Text.ttf")
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to load custom fonts", e);
        }
    }

    // Header font
    public static Font regular(float size) {
        return HEADER_FONT.deriveFont(size);
    }

    // Paragraph font
    public static Font text(float size) {
        return TEXT_FONT.deriveFont(size);
    }
}
