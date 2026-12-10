/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import javax.imageio.ImageIO;

/**
 *
 * @author amani
 */
public class Theme {

    private static Theme instance;

    private Theme getInstnace() {
        if (instance == null) {
            this.instance = new Theme();
        }
        return instance;
    }

    private Theme() {
    }

    public class Icons {

        public class ToolIcons {

            private final BufferedImage drawToolIcon;
            private final BufferedImage editToolIcon;
            private final BufferedImage rigToolIcon;
            private final BufferedImage dollRigToolIcon;
            private final BufferedImage animationToolIcon;
            private final BufferedImage sceneToolIcon;
            private final BufferedImage directorToolIcon;

            public ToolIcons() throws URISyntaxException, MalformedURLException, IOException {
                this.drawToolIcon = ImageIO.read(new URI("").toURL());
                this.editToolIcon = ImageIO.read(new URI("").toURL());
                this.rigToolIcon = ImageIO.read(new URI("").toURL());
                this.dollRigToolIcon = ImageIO.read(new URI("").toURL());
                this.animationToolIcon = ImageIO.read(new URI("").toURL());
                this.sceneToolIcon = ImageIO.read(new URI("").toURL());
                this.directorToolIcon = ImageIO.read(new URI("").toURL());
            }

            public BufferedImage getDrawToolIcon() {
                return drawToolIcon;
            }

            public BufferedImage getEditToolIcon() {
                return editToolIcon;
            }

            public BufferedImage getRigToolIcon() {
                return rigToolIcon;
            }

            public BufferedImage getDollRigToolIcon() {
                return dollRigToolIcon;
            }

            public BufferedImage getAnimationToolIcon() {
                return animationToolIcon;
            }

            public BufferedImage getSceneToolIcon() {
                return sceneToolIcon;
            }

            public BufferedImage getDirectorToolIcon() {
                return directorToolIcon;
            }

        }
    }

}
