import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

public class Rectangle
{
    public Point a, b, c, d;
    private static final Logger log = LoggerFactory.getLogger(Rectangle.class);

    Rectangle(Point a, Point e, Point f)
    {
        int maxX = Math.max(a.x, Math.max(e.x, f.x));
        int maxY = Math.max(a.y, Math.max(e.y, f.y));
        int minX = Math.min(a.x, Math.min(e.x, f.x));
        int minY = Math.min(a.y, Math.min(e.y, f.y));
        this.a = new Point(minX, maxY);
        b = new Point(minX, minY);
        c = new Point(maxX, minY);
        d = new Point(maxX, maxY);
        log.info("Создан с координатами ax = {}, ay = {},\nbx = {}, by = {}, cx = {}, cy = {}, dx = {}, dy = {}",
                a.x, a.y, b.x, b.y, c.x, c.y, d.x, d.y);
    }

    public double area()
    {
        double area = Math.abs((c.x - a.x) * (a.y - c.y));
        log.info("Выдана площадь прямоугольника равная {}", area);
        return area;
    }
}
