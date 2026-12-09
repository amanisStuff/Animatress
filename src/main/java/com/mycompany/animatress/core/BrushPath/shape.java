/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.core.BrushPath;

import java.util.ArrayList;

/**
 *
 * @author amani
 */
public class shape {

    ArrayList<BrushPath> brushPaths;
    boolean is_closed;

    public shape() {
        this.brushPaths = new ArrayList<>();
        this.is_closed = true;
    }

    public void addBrushPath(BrushPath path) {
        this.brushPaths.add(path);
    }

    public void removeBrushPath(int id) {
        brushPaths.remove(id);
    }

    public void removeBrushPath(BrushPath path) {
        brushPaths.remove(path);
    }
;

}
