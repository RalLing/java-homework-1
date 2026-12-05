package lesson3task2;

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