package lesson3task2;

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