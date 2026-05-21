import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.util.Random;

public class MonteCarlo
{
    private static final Logger log = LoggerFactory.getLogger(MonteCarlo.class);
    public static double MonteCarloArea(long N, Figure figure)
    {
        int M = 0;
        Random random = new Random();
        for (int i = 0; i < N; i++)
        {
            double x = figure.rec.a.x + (figure.rec.d.x - figure.rec.a.x) * random.nextDouble();
            double y = figure.rec.b.y + (figure.rec.d.y - figure.rec.c.y) * random.nextDouble();
            if(figure.pointInFigure(x, y))
            {
                M++;
            }
        }
        double area = figure.rec.area() * M / N;
        log.info("Выдана площадь с помощью метода Монте-Карло равная {}", area);
        return area;
    }
}
