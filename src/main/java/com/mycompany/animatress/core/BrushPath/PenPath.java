/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.core.BrushPath;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 *
 * @author amani
 */
public class PenPath {

    //TODO: stroke to be added
    private int stroke = 0xffffffff;
    private int strokeWidth = 5;
    ArrayList<PenPoint> points;

    protected PenPath(ArrayList<PenPoint> points) {
        this.points = points;
    }

    public PenPoint getFirstPoint() {
        return points.getFirst();
    }

    public PenPoint getLastPoint() {
        return points.getLast();
    }

    /**
     * Rotates a specific point to a given angle.
     *
     * @param id
     * @param degree in radial
     *
     */
    public void rotatePoint(int id, float degree) {
        points.get(id).setTangent(degree);
    }

    public void relocatePoint(int id, int x, int y) {
        points.get(id).setLocation(x, y);
    }

    public void relocateAllByOffset(int x_offset, int y_offset) {
        points.parallelStream().forEach(point -> point.offset(x_offset, y_offset));
    }
}
