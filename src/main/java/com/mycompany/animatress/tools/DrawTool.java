/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.tools;

import com.mycompany.animatress.core.shape.Shape;
import gui.MainWindow;
import java.awt.Point;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

/**
 *
 * @author amani
 */
public class DrawTool implements Tool {

    private static int color = 0xff000000;
    private static boolean isDrawing;

    @Override

    public JPanel getToolOptions() {
        return new JPanel();
    }

}
