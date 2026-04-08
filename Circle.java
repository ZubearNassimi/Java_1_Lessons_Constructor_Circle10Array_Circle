package Lessons.Constructor.Circle10Array;

public class Circle
{
    private double radius;
    private String color;

    public Circle(double r, String c)
    {
        radius = r;
        color = c;
    }
    public Circle()
    {
        radius = 1;
        color = "red";
    }

    public void setRadius(double r)
    {
        radius = r;
    }
    public double getRadius()
    {
        return radius;
    }
    public void setColor(String c)
    {
        color = c;
    }
    public String getColor()
    {
        return color;
    }

    public double computeArea()
    {
        return Math.PI * Math.pow(radius, 2);
    }
    public double computeDiameter()
    {
        return 2*radius;
    }
    public double computePerimeter()
    {
        return 2*Math.PI * radius;
    }
    public String toString()
    {
        return ("Radius: " +radius+" Color: "+color);
    }
    public boolean equals(Object obj)
    {
        Circle c = (Circle) obj;
        return (this.getRadius() == c.getRadius() && this.getColor() == c.getColor());
    }
}
