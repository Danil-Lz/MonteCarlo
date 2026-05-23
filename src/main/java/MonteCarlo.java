import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.util.Random;

public class MonteCarlo
{
    //Просчитывает площадь фигуры, с помощью метода Монте-Карло
    private static final Logger log = LoggerFactory.getLogger(MonteCarlo.class);
    public static double MonteCarloArea(long N, Figure figure)
    {
        int M = 0;
        Random random = new Random();
        for (int i = 0; i < N; i++)
        {
            double x = figure.rec.getA().x + (figure.rec.getC().x - figure.rec.getA().x) * random.nextDouble();
            double y = figure.rec.getC().y + (figure.rec.getA().y - figure.rec.getC().y) * random.nextDouble();
            if(figure.pointInFigure(x, y))
            {
                M++;
            }
        }
        double area = figure.rec.area() * M / N;
        log.debug("Выдана площадь с помощью метода Монте-Карло равная {}", area);
        return area;
    }
}
