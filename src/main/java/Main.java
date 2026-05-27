import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.awt.*;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        try {
            Logger log = LoggerFactory.getLogger(Main.class);
            Scanner input = new Scanner(System.in);
            String[][][] testInfo = new String[5][][];
            //Координаты тестовой фигуры (-10, -5), (-1, -5), (4, 1)
            System.out.println("Введите координаты x и y для каждой вершины треугольника ");
            Figures figure;
            try {
                figure = new Figure(new Point(input.nextInt(), input.nextInt()),
                        new Point(input.nextInt(), input.nextInt()), new Point(input.nextInt(), input.nextInt()));

            } catch (Exception e) {
                log.error("Неверно введённые данные");
                throw new IllegalArgumentException("Неверные данные. Необходимо вводить целые числа");
            }
            System.out.println("Площадь: " + figure.area());
            int N = 1000;
            for (int i = 0; i < testInfo.length; i++) {
                testInfo[i] = MonteCarlo.MonteCarloAreaInfo(N, figure);
                N *= 10;
            }
            log.info("Вывод таблицы");
            BuildTable.printTable(testInfo);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
