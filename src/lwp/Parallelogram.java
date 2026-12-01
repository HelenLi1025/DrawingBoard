package lwp;

import java.awt.*;

//平行四边形类，继承Graph类
class Parallelogram extends Graph{
    public Parallelogram() {
        super();
    }

    public Parallelogram(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);
        g.setStroke(new BasicStroke(strokeWidth));
        int a=Math.min(start.x, end.x);
        int b=Math.max(start.x, end.x);
        int c=Math.min(start.y, end.y);
        int d=Math.max(start.y, end.y);
        int width=Math.abs(start.x- end.x);//矩形宽
        int height=Math.abs(start.y- end.y);//矩形长

        if(fill) {
            g.fillPolygon(new int[]{a, a - width/2, b- width/2, b}, new int[]{c, c + height, c + height, c}, 4);
        }else {
            g.drawPolygon(new int[]{a, a - width/2, b- width/2, b}, new int[]{c, c + height, c + height, c}, 4);
        }
    }
}