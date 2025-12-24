import models.Circle;
import models.Rectangle;
import models.Shape;
import models.Triangle;

public class MyApplication {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Rectangle(4, 5);
        shapes[1] = new Triangle(3, 4, 5);
        shapes[2] = new Circle(5);

        for (Shape shape : shapes) {
            printShape(shape);
        }
    }

    public static void printShape(Shape shape) {
        System.out.println("Area: " + shape.area());
        System.out.println("Perimeter: " + shape.perimeter());
        System.out.println("++++++++++++++++++++++++++++++++++");
    }
}
