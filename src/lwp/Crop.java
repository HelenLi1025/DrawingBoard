package lwp;

import java.awt.*;
import java.util.ArrayList;

//裁剪类，继承Graph类
class Crop extends Graph{
    ArrayList<Point> points=new ArrayList<>();//线条上的点的集合

    public Crop() {
        super();
    }

    public Crop(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(Color.WHITE);
        g.setStroke(new BasicStroke(strokeWidth));

        if(type=="rect-crop"){//矩形裁剪
            int x=Math.min(start.x, end.x);
            int y=Math.min(start.y, end.y);
            int width=Math.abs(start.x- end.x);
            int height=Math.abs(start.y- end.y);
            g.fillRect(x,y,width,height);
        }else if(type=="oval-crop"){//椭圆裁剪
            int x=Math.min(start.x, end.x);
            int y=Math.min(start.y, end.y);
            int width=Math.abs(start.x- end.x);
            int height=Math.abs(start.y- end.y);
            g.fillOval(x,y,width,height);
        }
    }

    @Override
    void addPoint(){
        points.add(end);
    }
}
