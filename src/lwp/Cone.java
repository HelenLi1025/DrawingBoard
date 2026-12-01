package lwp;

import java.awt.*;

//圆锥类，继承Graph类
class Cone extends Graph{
    public Cone() {
        super();
    }

    public Cone(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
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
            g.fillPolygon(new int[] {x, x+width/2, x+width},new int[] {y+height,y,y+height},3);
            g.drawArc(x, y+height*3/4, width,height/2,0,-180);
            g.drawArc(x, y+height*3/4, width,height/2,0,180);
            g.setColor(Color.white);
            g.fillArc(x, y+height*3/4, width,height/2,0,180);
        }else {
            g.drawPolygon(new int[] {x, x+width/2, x+width},new int[] {y+height,y,y+height},3);
            g.drawArc(x, y+height*3/4, width,height/2,0,-180);
            g.drawArc(x, y+height*3/4, width,height/2,0,180);
        }
    }
}
