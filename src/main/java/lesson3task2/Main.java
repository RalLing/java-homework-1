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

interface Shape {
    String getName();
    String getFillColor();
    String getBorderColor();

    // Массив сторон фигуры (для многоугольников)
    default double[] getSides() {
        return new double[0];
    }

    default double getPerimeter() {
        double sum = 0;
        for (double side : getSides()) {
            sum += side;
        }
        return sum;
    }

    default double getArea() {
        double[] sides = getSides();
        if (sides.length == 3) {
            double p = getPerimeter() / 2.0;
            return Math.sqrt(p * (p - sides[0]) * (p - sides[1]) * (p - sides[2]));
        }
        throw new UnsupportedOperationException("Переопределите метод getArea() для фигуры: " + getName());
    }

    default void printInfo() {
        System.out.printf(
                "%s -> Периметр: %.2f | Площадь: %.2f | Цвет фона: %s | Цвет границ: %s%n",
                getName(),
                getPerimeter(),
                getArea(),
                getFillColor(),
                getBorderColor()
        );
    }
}

abstract class ColoredShape implements Shape {
    private final String fillColor;
    private final String borderColor;

    protected ColoredShape(String fillColor, String borderColor) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}

class Circle extends ColoredShape {
    private final double radius;

    public Circle(double radius, String fillColor, String borderColor) {
        super(fillColor, borderColor);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше 0");
        }
        this.radius = radius;
    }

    @Override
    public String getName() {
        return "Круг";
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends ColoredShape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height, String fillColor, String borderColor) {
        super(fillColor, borderColor);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Стороны прямоугольника должны быть больше 0");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public String getName() {
        return "Прямоугольник";
    }

    @Override
    public double[] getSides() {
        return new double[]{width, height, width, height};
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class Triangle extends ColoredShape {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c, String fillColor, String borderColor) {
        super(fillColor, borderColor);
        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Треугольник с такими сторонами не существует");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public String getName() {
        return "Треугольник";
    }

    @Override
    public double[] getSides() {
        return new double[]{a, b, c};
    }
}
