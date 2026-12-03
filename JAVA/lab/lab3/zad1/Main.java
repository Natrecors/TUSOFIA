package lab.lab3.zad1;


public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[5];
        shapes[0] = new Circle("Червен", 5);
        shapes[1] = new Circle("Син", 3.5);
        shapes[2] = new Circle("Зелен", 7.2);
        shapes[3] = new Rectangle("Жълт", 4, 6);
        shapes[4] = new Rectangle("Черен", 5, 5);

        Shape largestShape = shapes[0];

        for (Shape shape : shapes) {
            shape.printInfo();
            if (shape.calculateArea() > largestShape.calculateArea()) {
                largestShape = shape;
            }
        }

        System.out.println("\nФигура с най-голямо лице:");
        largestShape.printInfo();
    }
}
