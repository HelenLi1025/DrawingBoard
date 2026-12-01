package lwp;

import lwp.Graph;

import java.awt.*;

//直线类，继承Graph类
class Line extends Graph {
    public Line() {
        super();
    }

    public Line(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);//设置颜色
        g.setStroke(new BasicStroke(strokeWidth));//设置粗细
        g.drawLine(start.x, start.y, end.x, end.y);//绘制直线
    }
}