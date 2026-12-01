package lwp;

import java.awt.*;

//长方体类，继承Graph类
class Cuboid extends Graph{
    public Cuboid() {
        super();
    }

    public Cuboid(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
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
        int m=(int)((b-a)*Math.cos(Math.PI/4)*Math.sin(Math.PI/4));
        int n=(int)((b-a)*Math.cos(Math.PI/4)*Math.sin(Math.PI/4));

        if(fill){
            g.fillRect(Math.min(start.x, end.x), Math.min(start.y, end.y), Math.abs(start.x-end.x),Math.abs(start.y-end.y));//正面
            g.fillPolygon(new int[] {a, a+m, b+m,b},new int[] {c,c-n,c-n,c},4);//顶面
            g.setColor(Color.black);
            g.fillPolygon(new int[] {b, b, b+m,b+m},new int[] {c,d,d-n,c-n},4);//侧面
        }else {
            g.drawRect(Math.min(start.x, end.x), Math.min(start.y, end.y), Math.abs(start.x-end.x),Math.abs(start.y-end.y));//正面
            g.drawPolygon(new int[] {a, a+m, b+m,b},new int[] {c,c-n,c-n,c},4);//顶面
            g.drawPolygon(new int[] {b, b, b+m,b+m},new int[] {c,d,d-n,c-n},4);//侧面
        }
    }
}