package lesson3task2;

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