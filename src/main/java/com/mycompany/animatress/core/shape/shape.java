/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.core.shape;

import com.mycompany.animatress.core.penpath.PenPath;
import java.util.ArrayList;
import com.mycompany.animatress.core.asset.RasterObject;

/**
 *
 * @author amani
 */
public class Shape implements RasterObject {

    private ArrayList<PenPath> penPaths;
    private boolean closed;

    public Shape() {
        this.penPaths = new ArrayList<>();
        this.closed = true;
    }

    public void addBrushPath(PenPath path) {
        this.penPaths.add(path);
    }

    public void removeBrushPath(int id) {
        penPaths.remove(id);
    }

    public void removeBrushPath(PenPath path) {
        penPaths.remove(path);
    }

    public void getOpenPoints() {
    }

    private void ivalueateIfClosed() {
        if (penPaths.size() < 2) {
            closed = penPaths.get(0).getFirstPoint() == penPaths.get(0).getLastPoint();
        }
        for (int i = 1; i < penPaths.size(); i++) {

        }
    }

}
