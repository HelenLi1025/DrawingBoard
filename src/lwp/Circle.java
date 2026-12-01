package lwp;

import java.awt.*;

//圆类，继承Graph类
class Circle extends Graph{
    public Circle() {
        super();
    }

    public Circle(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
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
        int r=Math.max(width, height);
        int cx=x+r/2;
        int cy=y+r/2;
        if(fill){
            g.fillOval(x, y, r,r);//绘制填充圆
        }else {
            g.fillOval(cx, cy,5,5);
            g.drawOval(x, y, r,r);//绘制填充圆
        }
    }
}