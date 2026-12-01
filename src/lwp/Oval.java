package lwp;

import java.awt.*;

//椭圆类，继承Graph类
class Oval extends Graph{
    public Oval() {
        super();
    }

    public Oval(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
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
            g.fillOval(x,y,width,height);//绘制填充椭圆
        }else {
            g.drawOval(x,y,width,height);//绘制无填充椭圆
        }
    }
}
