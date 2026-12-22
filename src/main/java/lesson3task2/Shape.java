package lesson3task2;

interface Shape {
    String getName();
    String getFillColor();
    String getBorderColor();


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
