package lwp;

import java.awt.*;

//曲线类，继承Graph类
class Curve extends Graph{
    public Curve() {
        super();
    }

    public Curve(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);//设置颜色
        g.setStroke(new BasicStroke(strokeWidth));//设置粗细
        int width=Math.abs(start.x- end.x);
        int height=Math.abs(start.y- end.y);
        g.drawArc(start.x, start.y, width, height, 0, 180);//绘制曲线
    }
}