package lwp;

import java.awt.*;

//文字类，继承Graph类
class Word extends Graph {//输入文字类
    public Word() {
        super();
    }

    public Word(String type, Color color, float strokeWidth, Point start, Point end, String s, Font font) {
        super(type, color, strokeWidth, start, end, s, font);
    }

    @Override
    void draw(Graphics2D g) {
        g.setPaint(color);
        g.setStroke(new BasicStroke(strokeWidth));
        g.setFont(font);
        if (s != null)
            g.drawString(s,start.x,start.y);
    }
}
