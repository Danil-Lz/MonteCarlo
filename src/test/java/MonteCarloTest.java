import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MonteCarloTest
{
    static Figure figure;
    static int count = 0;
    static final Logger log = LoggerFactory.getLogger(MonteCarloTest.class);
    //До тестов
    @BeforeAll
    public static void setUp()
    {
        log.info("Запуск тестов");
        figure = new Figure(new Point(-10, -5), new Point(-1,-5), new Point(4, 1));
    }

    @BeforeEach
    public void setUpTest()
    {
        log.info("{} тест", count + 1);
    }
    //Тест с подставлением разных N
    @ParameterizedTest
    @ValueSource(ints = {1000, 10000, 100000, 1000000, 10000000, 100000000})
    void testMonteCarlo(int N)
    {
        double result = MonteCarlo.MonteCarloArea(N, figure);
        log.info("Результат: {}", result);
        assertEquals(result, figure.areaOfTriangle(), 0.1);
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
    }
}
