/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.core.shape;

import com.mycompany.animatress.core.BrushPath.PenPath;
import java.util.ArrayList;

/**
 *
 * @author amani
 */
public class Shape {

    ArrayList<PenPath> brushPaths;
    boolean is_closed;

    public Shape() {
        this.brushPaths = new ArrayList<>();
        this.is_closed = true;
    }

    public void addBrushPath(PenPath path) {
        this.brushPaths.add(path);
    }

    public void removeBrushPath(int id) {
        brushPaths.remove(id);
    }

    public void removeBrushPath(PenPath path) {
        brushPaths.remove(path);
    }
;

}
