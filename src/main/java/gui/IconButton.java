/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.Action;
import javax.swing.JButton;

/**
 *
 * @author amani
 */
public class IconButton extends JButton {

    private IconButton(String icon, Action action) {
        this.setFont(Theme.getInstance().getIconFont(CENTER_ALIGNMENT));
        this.setText(icon);
        this.setAction(action);
    }

    public IconButton createIcon(String icon, Action action) {
        return new IconButton(icon, action);
    }
}
