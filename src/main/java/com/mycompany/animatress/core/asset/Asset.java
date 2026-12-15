/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animatress.core.asset;

import com.mycompany.animatress.core.shape.Shape;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javafx.util.Pair;

/**
 *
 * @author amani
 */
public class Asset implements RasterObject {

    private final List<Pair<RasterObject, Point>> rasterList;

    public Asset() {
        this.rasterList = new ArrayList<>();
    }

    public Asset(List<Pair<RasterObject, Point>> initialItems) {
        this.rasterList = new ArrayList<>();
        if (initialItems != null) {
            for (Pair<RasterObject, Point> item : initialItems) {
                addItem(item);
            }
        }
    }

    private static void collectShapes(RasterObject node, List<Shape> result) {
        if (node instanceof Shape shape) {
            result.add(shape);
        } else if (node instanceof Asset asset) {
            for (Pair<RasterObject, Point> child : asset.rasterList) {
                collectShapes(child.getKey(), result);
            }
        }
    }

    public Pair<RasterObject, Point> getItem(int index) {
        return rasterList.get(index);
    }

    public RasterObject getRasterObject(int index) {
        return rasterList.get(index).getKey();
    }

    public Point getPoint(int index) {
        return rasterList.get(index).getValue();
    }

    public void addItem(Pair<RasterObject, Point> item) {
        rasterList.add(Objects.requireNonNull(item, "Raster item cannot be null"));
    }

    public void addItem(RasterObject rasterObject, Point point) {
        Objects.requireNonNull(rasterObject, "RasterObject cannot be null");
        Objects.requireNonNull(point, "Point cannot be null");
        rasterList.add(new Pair<>(rasterObject, point));
    }

    public Pair<RasterObject, Point> removeItem(int index) {
        return rasterList.remove(index);
    }

    public boolean removeItem(Pair<RasterObject, Point> item) {
        return rasterList.remove(item);
    }

    public void clearItems() {
        rasterList.clear();
    }

    public int size() {
        return rasterList.size();
    }

    public boolean isEmpty() {
        return rasterList.isEmpty();
    }
}
