import java.awt.*;

public class Main
{
    static void main()
    {
        Figure fig = new Figure(new Point(7, 1), new Point(2,3), new Point(15, 7));
        double area = MonteCarlo.MonteCarloArea(1000000000, fig);
        System.out.println("Площадь Монте-Карло: "+ area);
        System.out.println("Площадь : "+ fig.area());
    }
}
