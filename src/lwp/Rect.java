package lwp;

import java.awt.*;

//矩形类，继承Graph类
class Rect extends Graph{
    public Rect() {
        super();
    }

    public Rect(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);
        g.setStroke(new BasicStroke(strokeWidth));
        int x=Math.min(start.x, end.x);//起始位置x值
        int y=Math.min(start.y, end.y);//起始位置y值
        int width=Math.abs(start.x- end.x);//矩形宽
        int height=Math.abs(start.y- end.y);//矩形长
        //是否填充
        if(fill){
            g.fillRect(x,y,width,height);//绘制填充矩形
        }else {
            g.drawRect(x,y,width,height);//绘制无填充矩形
        }
    }
}
