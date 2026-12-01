package lwp;

import java.awt.*;

//圆角矩形类，继承Graph类
class RoundRect extends Graph{
    public RoundRect() {
        super();
    }

    public RoundRect(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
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
            g.fillRoundRect(x, y,width, height,50,35);//绘制填充圆角矩形
        }else {
            g.drawRoundRect(x, y,width, height,50,35);//绘制无填充圆角矩形
        }
    }
}