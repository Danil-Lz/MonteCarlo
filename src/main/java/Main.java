import java.awt.*;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        //Координаты тестовой фигуры (-10, -5), (-1, -5), (4, 1)
        System.out.println("Введите координаты x и y для каждой вершины треугольника");
        Figure figure = new Figure(new Point(input.nextInt(), input.nextInt()),
                new Point(input.nextInt(), input.nextInt()), new Point(input.nextInt(), input.nextInt()));
        //Массив для хранения информации о экспериментах
        String[][] testInfo = new String[6][4];
        int N = 1000;
        // 6 повторений эксперимента
        for(int i = 0; i < testInfo.length; i++)
        {
            long startTime = System.currentTimeMillis();
            double area = MonteCarlo.MonteCarloArea(N, figure);
            long resultTime = System.currentTimeMillis() - startTime;
            System.out.println("Площадь Монте-Карло: " + area);
            System.out.println("Площадь : " + figure.areaOfTriangle());
            testInfo[i][0] = "" + N;
            testInfo[i][1] = "" + area;
            testInfo[i][2] = "" + (Math.abs(area - figure.areaOfTriangle())/area * 100);
            testInfo[i][3] = "" + resultTime;
            N*=10;
        }
        //Вывод в таблицу
        BuildTable.printTable(testInfo);
    }
}
