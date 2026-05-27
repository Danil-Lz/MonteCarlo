public abstract class Figures implements Comparable<Figures>
{
    public Rectangle rec;
    public abstract double area();
    public abstract boolean pointInFigure(double x, double y);
}
