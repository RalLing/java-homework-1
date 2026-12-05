package lesson3task2;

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