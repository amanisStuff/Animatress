/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.animatress;

import com.mycompany.animatress.tools.DrawTool;
import com.mycompany.animatress.tools.Tool;
import gui.MainWindow;
import java.io.File;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import org.apache.batik.swing.JSVGCanvas;

/**
 *
 * @author amani
 */
public class Animatress {

    private Tool activeTool = new DrawTool();

    public static void main(String[] args) {
        /*
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Batik SVG Viewer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JSVGCanvas canvas = new JSVGCanvas();
            canvas.setURI(new File("layout.svg").toURI().toString());
            frame.getContentPane().add(canvas);
            frame.setSize(600, 450);
            frame.setVisible(true);
        });*/

        MainWindow.getinstance().setVisible(true);
    }
}
