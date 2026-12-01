package lwp;

import java.awt.*;

//五边型形类，继承Graph类
class Pentagon extends Graph{
    public Pentagon() {
        super();
    }

    public Pentagon(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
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

        if(fill){
            g.fillPolygon(new int[] {x, x+width/2, x+width,x+width*3/4,x+width*1/4},new int[] {y+height*2/5,y,y+height*2/5,y+height,y+height},5);
        }else {
            g.drawPolygon(new int[] {x, x+width/2, x+width,x+width*3/4,x+width*1/4},new int[] {y+height*2/5,y,y+height*2/5,y+height,y+height},5);
        }
    }
}