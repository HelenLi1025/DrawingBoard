package lwp;

import javax.swing.text.html.HTMLDocument;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
public abstract class Graph implements Serializable{
    String type="line";//设置线条
    Color color=Color.black;//画笔颜色
    float strokeWidth=1.0f;//画笔粗细
    boolean fill=false;//是否填充
    Point start=new Point(0,0);//起始点
    Point end=new Point(0,0);//终点
    String s;
    BufferedImage image;

    Font font;

    public Graph() {}

    public Graph(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        this.type = type;
        this.color = color;
        this.strokeWidth = strokeWidth;
        this.fill = fill;
        this.start = start;
        this.end = end;
    }

    public Graph(String type, Color color, float strokeWidth, Point start, Point end, String s, Font font) {
        this.type = type;
        this.color = color;
        this.strokeWidth = strokeWidth;
        this.start = start;
        this.end = end;
        this.s = s;
        this.font = font;
    }

    public Graph(String type, float strokeWidth, Point start, Point end, BufferedImage image) {
        this.type = type;
        this.strokeWidth = strokeWidth;
        this.start = start;
        this.end = end;
        this.image = image;
    }

    void addPoint(){
    }

    abstract void draw(Graphics2D g);//抽象方法
}