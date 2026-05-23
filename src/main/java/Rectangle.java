import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

public class Rectangle
{
    //Для хранения информации о прямоугольнике используются 2 точки. Левая верхняя и правая нижняя
    private final Point a;
    private final Point c;
    private static final Logger log = LoggerFactory.getLogger(Rectangle.class);

    Rectangle(Point a, Point e, Point f)
    {
        int maxX = Math.max(a.x, Math.max(e.x, f.x));
        int maxY = Math.max(a.y, Math.max(e.y, f.y));
        int minX = Math.min(a.x, Math.min(e.x, f.x));
        int minY = Math.min(a.y, Math.min(e.y, f.y));
        this.a = new Point(minX, maxY);
        c = new Point(maxX, minY);
        log.info("Создан прямоугольник с координатами ax = {}, ay = {},\nbx = {}, by = {}, cx = {}, cy = {}, dx = {}, dy = {}",
                this.a.x, this.a.y, this.a.x, c.y, c.x, c.y, c.x, this.a.y);
    }

    public Point getA() {
        return a;
    }
    public Point getC()
    {
        return c;
    }
    //Вывод площади прямоугольника
    public double area()
    {
        double area = Math.abs((c.x - a.x) * (a.y - c.y));
        log.debug("Выдана площадь прямоугольника равная {}", area);
        return area;
    }
}
