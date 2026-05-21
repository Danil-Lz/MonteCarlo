import java.awt.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * Фигура aef варианта 23
 */
public class Figure implements Comparable<Figure>
{
    private static final Logger log = LoggerFactory.getLogger(Figure.class);
    private final double EPS = 1e-8;
    private final Point a;
    private final Point e;
    private final Point f;
    Figure(Point a, Point e, Point f)
    {
        this.a = a;
        this.e = e;
        this.f = f;
        log.info("Созданы точки с координатами x1 = {}, y1 = {}, x2 = {}, y2 = {}, x3 = {}, y3 = {}",
                this.a.x, this.a.y, this.e.x, this.e.y, this.f.x, this.f.y);
        if (areaOfTriangle(a, e, f) < EPS)
        {
            throw new IllegalArgumentException("Точки не могут быть на одной линии");
        }
    }

    private double areaOfTriangle(Point a, Point e, Point f)
    {
        double area = Math.abs(0.5 * (a.x * (e.y - f.y) + e.x * (f.y - a.y) + f.x * (a.y - e.y)));
        log.info("Выдана площадь равная: {}", area);
        return area;
    }

    public int compareTo(Figure o) {
        double areaDiff = areaOfTriangle(a, e, f) - areaOfTriangle(o.a, o.e, o.f);
        if (areaDiff < 0)
        {
            log.info("При сравнении выдано -1");
            return -1;
        }
        else if (areaDiff > 0)
        {
            log.info("При сравнении выдано 1");
            return 1;
        }
        log.info("При сравнении выдано 0");
        return 0;
    }
}
