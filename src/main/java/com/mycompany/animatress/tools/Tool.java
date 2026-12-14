/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.tools;

import com.mycompany.animatress.core.shape.Shape;
import javax.swing.JPanel;

/**
 *
 * @author amani
 */
public interface Tool {

    public JPanel getToolOptions();

    public Shape applyToShape(Shape shape);

}
