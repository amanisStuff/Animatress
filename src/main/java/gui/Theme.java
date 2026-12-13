/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;

/**
 *
 * @author amani
 */
public class Theme {

    private static Theme instance;
    private final Font baseIconFont;

    private Theme() {
        this.baseIconFont = loadIconFont("/path/to/your-icon-font.ttf");
    }

    public static synchronized Theme getInstance() {
        if (instance == null) {
            instance = new Theme();
        }
        return instance;
    }

    private Font loadIconFont(String resourcePath) {
        try (InputStream is = Theme.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IllegalArgumentException("Icon font not found on classpath: " + resourcePath);
            }
            Font loaded = Font.createFont(Font.TRUETYPE_FONT, is);
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(loaded);
            return loaded;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load icon font: " + resourcePath, e);
        }
    }

    Font getIconFont(float size) {
        return baseIconFont.deriveFont(size);
    }
}
