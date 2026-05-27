import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;

public class MonteCarlo
{
    //Просчитывает площадь фигуры, с помощью метода Монте-Карло
    private static final Logger log = LoggerFactory.getLogger(MonteCarlo.class);
    private static double MonteCarloArea(long N, Figures figure)
    {
        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(cores);
        double area;
        long M = 0;
        if(N >= 100000) {
            log.debug("Выбран многопоточный способ");
            List<Future<Long>> futures = new ArrayList<>();
            long threadsN = N / cores;
            long threadsRemN = N % cores;
            for (int i = 0; i < cores; i++) {
                long threadN;
                if (threadsRemN > 0) {
                    threadN = threadsN + 1;
                    threadsRemN--;
                } else {
                    threadN = threadsN;
                }
                futures.add(pool.submit(() -> MonteCarloLoop(threadN, figure)));
            }
            for (Future<Long> num : futures) {
                try {
                    M += num.get();
                } catch (Exception e) {
                    pool.shutdownNow();
                    log.error(e.getMessage());
                    throw new RuntimeException(e);
                }
            }
            pool.close();
        }
        else
        {
            log.debug("Выбран однопоточный способ");
            for(int i = 0; i < N; i++)
            {
                Random random = new Random();
                double x = figure.rec.getA().x + (figure.rec.getC().x - figure.rec.getA().x) * random.nextDouble();
                double y = figure.rec.getC().y + (figure.rec.getA().y - figure.rec.getC().y) * random.nextDouble();
                if (figure.pointInFigure(x, y))
                {
                    M++;
                }
            }
        }
        log.debug("Количество точек, попавших в фигуру: {}", M);
        area = figure.rec.area() * M / N;
        log.debug("Выдана площадь с помощью метода Монте-Карло равная {}", area);
        return area;
    }

    private static long MonteCarloLoop(long N, Figures figure)
    {
        int M = 0;
        for(int i = 0; i < N; i++)
        {
            double x = figure.rec.getA().x + (figure.rec.getC().x - figure.rec.getA().x) * ThreadLocalRandom.current().nextDouble();
            double y = figure.rec.getC().y + (figure.rec.getA().y - figure.rec.getC().y) * ThreadLocalRandom.current().nextDouble();
            if (figure.pointInFigure(x, y))
            {
                M++;
            }
        }
        return M;
    }

    public static String[][] MonteCarloAreaInfo(long N, Figures figure)
    {
        String[][] testInfo = new String[6][5];
        for (int i = 0; i < testInfo.length; i++)
        {
            log.info("{} эксперимент с N = {}", (i + 1), N);
            long startTime = System.currentTimeMillis();
            double area = MonteCarloArea(N, figure);
            long resultTime = System.currentTimeMillis() - startTime;
            testInfo[i][0] = "" + (i + 1);
            testInfo[i][1] = "" + N;
            testInfo[i][2] = "" + area;
            testInfo[i][3] = "" + (Math.abs(area - figure.area())/area * 100);
            testInfo[i][4] = "" + resultTime;
        }
        return testInfo;
    }
}
