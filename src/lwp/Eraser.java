package lwp;

import java.awt.*;
import java.util.ArrayList;

//橡皮擦类，继承Graph类
class Eraser extends Graph{
    ArrayList<Point> points=new ArrayList<>();//线条上的点的集合

    public Eraser() {
        super();
    }

    public Eraser(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(Color.WHITE);
        g.setStroke(new BasicStroke(strokeWidth));

        if(points.size()>1) {
            Point point = points.get(0);
            for (Point p : points) {
                g.drawLine(point.x, point.y, p.x, p.y);
                point = p;
            }
        }
    }

    @Override
    void addPoint(){
        points.add(end);
    }
}
