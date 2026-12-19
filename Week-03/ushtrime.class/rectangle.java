class rectangle extends shape {
    private final double width;
    private final double height;

    rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}
