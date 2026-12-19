class square extends shape {
    private final double side;

    square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}
