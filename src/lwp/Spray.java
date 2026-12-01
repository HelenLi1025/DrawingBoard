package lwp;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

//喷射类，继承Graph类
class Spray extends Graph {
    ArrayList<Point> points=new ArrayList<>();//线条上的点的集合

    public Spray() {
        super();
    }

    public Spray(String type, Color color, float strokeWidth, boolean fill, Point start, Point end) {
        super(type, color, strokeWidth, fill, start, end);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);
        g.setStroke(new BasicStroke(strokeWidth));

        if(points.size()>1){
            Point point=points.get(0);
            for(Point p:points){
                g.drawLine(p.x, p.y, p.x, p.y);
                point=p;
            }
        }
    }

    @Override
    void addPoint(){
        points.add(end);
        Random rand = new Random();
        for (int i = 0; i < 200; i++) {
            int m =(int)((rand.nextGaussian()+3)*(50)/5-25);//高斯-正态函数生成随机数：生成均差为3，方差为50的随机数
            int n =(int)((rand.nextGaussian()+3)*(50)/5-25);//产生a到b范围的随机数，覆盖了99%的区间:(rand.nextGaussian()+3)*(b-a)/6+a
            Point point=new Point(end.x+m,end.y+n);
            points.add(point);
        }
    }
}

