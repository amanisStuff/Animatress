package com.mycompany.animatress.core.penpath;

import java.awt.Point;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author amani
 */
public class PenPoint {

    private static final double EPSILON = 1e-9;
    private Point location;
    private float tangent;

    protected PenPoint(int x, int y, float tangent) {
        this.location.x = x;
        this.location.x = y;
        this.tangent = tangent;
    }

    protected void setLocation(int x, int y) {
        this.location.x = x;
        this.location.y = y;
    }

    public void setTangent(float tangent) {
        this.tangent = tangent;
    }

    public int getX() {
        return location.x;
    }

    public int getY() {
        return location.y;
    }

    public float getTangent() {
        return tangent;
    }

    @Override
    public String toString() {
        return "BrushPoint{" + "x=" + location.x + ", y=" + location.y + ", tangent=" + tangent + '}';
    }

    public void offset(int x_offset, int y_offset, float tangent_offset) {
        this.tangent += tangent_offset;
        this.location.x += x_offset;
        this.location.y += y_offset;
    }

    public void offset(int x_offset, int y_offset) {
        this.location.x += x_offset;
        this.location.y += y_offset;
    }

    private boolean areThoseFloatsEqual(float a, float b) {
        return Math.abs(a - b) < EPSILON;
    }

    public boolean isEquivalentTo(PenPoint point) {
        if (!isCoincidentWith(point)) {
            return false;
        }
        {
            return this.getTangent() == point.getTangent();
        }
    }

    public boolean isCoincidentWith(PenPoint point) {
        return this.getX() == point.getX() && this.getY() == point.getY();
    }
}
