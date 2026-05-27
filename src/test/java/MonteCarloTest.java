import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MonteCarloTest
{
    private static Figure figure;
    private static int count = 0;
    private static String[][][] testInfo;
    private static double delta = 15;
    private static final Logger log = LoggerFactory.getLogger(MonteCarloTest.class);
    //До тестов
    @BeforeAll
    public static void setUp()
    {
        log.info("Запуск тестов");
        testInfo = new String[5][][];
        figure = new Figure(new Point(-10, -5), new Point(-1,-5), new Point(4, 1));
    }

    @BeforeEach
    public void setUpTest()
    {
        log.info("{} тест", count + 1);
    }
    //Тест с подставлением разных N
    @ParameterizedTest
    @ValueSource(ints = {1000, 10000, 100000, 1000000, 10000000})
    void testMonteCarlo(int N)
    {
        testInfo[count] = MonteCarlo.MonteCarloAreaInfo(N, figure);
        for (int i = 0; i < testInfo[count].length; i++)
        {
            assertEquals(0, Double.parseDouble(testInfo[count][i][3]), delta);
        }
    }

    @AfterEach
    public void afterTest()
    {
        count++;
        delta/=3;
    }

    @AfterAll
    public static void afterAll()
    {
        log.info("Конец тестов");
        BuildTable.printTable(testInfo);
    }
}
