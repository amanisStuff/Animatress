package com.mycompany.animatress.core.BrushPath;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author amani
 */
public class BrushPoint {

    private int x;
    private int y;
    private float tangent;

    protected BrushPoint(int x, int y, float tangent) {
        this.x = x;
        this.y = y;
        this.tangent = tangent;
    }

    protected void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setTangent(float tangent) {
        this.tangent = tangent;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public float getTangent() {
        return tangent;
    }

    @Override
    public String toString() {
        return "BrushPoint{" + "x=" + x + ", y=" + y + ", tangent=" + tangent + '}';
    }

    public void offset(int x_offset, int y_offset, float tangent_offset) {
        this.tangent += tangent_offset;
        this.x += x_offset;
        this.y += y_offset;
    }

    public void offset(int x_offset, int y_offset) {
        this.x += x_offset;
        this.y += y_offset;
    }
}
