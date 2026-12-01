package lwp;

import java.awt.*;
import java.awt.image.BufferedImage;

//粘贴板类，继承Graph类
class Image extends Graph{
    public Image() {
    }

    public Image(String type, float strokeWidth, Point start, Point end, BufferedImage image) {
        super(type, strokeWidth, start, end, image);
    }

    @Override
    void draw(Graphics2D g) {
        int width= (int) (10*strokeWidth);
        int height= (int) (10*strokeWidth);

        g.drawImage(image,start.x,start.y,width,height,null);
    }
}
