package lesson3task2;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0, "Красный", "Чёрный");
        Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Белый");
        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Зелёный", "Жёлтый");

        Shape[] shapes = {circle, rectangle, triangle};
        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}







