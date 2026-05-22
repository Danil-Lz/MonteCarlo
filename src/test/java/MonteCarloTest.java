import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

public class MonteCarloTest
{
    static Figure figure;
    static String[][] testInfo;
    static int count = 0;
    long startTime;
    static final Logger log = LoggerFactory.getLogger(MonteCarloTest.class);

    @BeforeAll
    public static void setUp()
    {
        log.info("Запуск тестов");
        testInfo = new String[5][4];
        figure = new Figure(new Point(7, 1), new Point(2,3), new Point(15, 7));
    }

    @BeforeEach
    public void setUpTest()
    {
        log.info("{} тест", count + 1);
        startTime = System.currentTimeMillis();
    }

    @ParameterizedTest
    @ValueSource(ints = {1000, 10000, 100000, 1000000, 10000000})
    void testMonteCarlo(int N)
    {
        double result = MonteCarlo.MonteCarloArea(N, figure);
        long resultTime = System.currentTimeMillis() - startTime;
        log.info("Результат: {}, время: {}", result, resultTime);
        testInfo[count][0] = "" + N;
        testInfo[count][1] = "" + result;
        testInfo[count][2] = "" + (Math.abs(result - figure.area())/result * 100);
        testInfo[count][3] = "" + resultTime;
    }

    @AfterEach
    public void afterTest()
    {

        count++;
    }

    @AfterAll
    public static void afterAll()
    {
        log.info("Конец тестов");
        BuildTable.printTable(testInfo);
    }
}
