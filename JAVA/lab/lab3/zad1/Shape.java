package lab.lab3.zad1;

public abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    public abstract double calculateArea();
    public abstract double calculatePerimeter();

    public void printInfo() {
        System.out.printf("Цвят: %s, Лице: %.2f, Периметър: %.2f%n", 
            color, calculateArea(), calculatePerimeter());
    }
}