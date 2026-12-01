package lwp;

import java.awt.*;

//圆柱类，继承Graph类
class Cylinder extends Graph{
    public Cylinder() {
        super();
    }

    public Cylinder(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);
        g.setStroke(new BasicStroke(strokeWidth));
        int x=Math.min(start.x, end.x);
        int y=Math.min(start.y, end.y);
        int width=Math.abs(start.x- end.x);
        int height=Math.abs(start.y- end.y);
        if(fill){
            g.fillRect(x,y+height/4,width,height);
            g.drawArc(x, y,width,height/2,0,180);
            g.fillArc(x, y+height, width,height/2,0,-180);
            g.setColor(Color.white);
            g.fillArc(x, y,width,height/2,0,-180);
        }else {
            g.drawRect(x,y+height/4,width,height);
            g.drawArc(x, y,width,height/2,0,180);
            g.drawArc(x, y,width,height/2,0,-180);
            g.drawArc(x, y+height, width,height/2,0,-180);
        }
    }
}
