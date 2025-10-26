public class Triangle {
    //fields
    private final int side1;
    private final int side2;
    private final int side3;

    //constructor
    public Triangle(int side1, int side2, int side3) {
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new IllegalArgumentException("Side lengths must be strictly positive.");
        }
        if (!isValidTriangle(side1, side2, side3)) {
            throw new IllegalArgumentException("Triangular inequalities not satisfied!");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // Private helper method to check triangular inequalities
    private boolean isValidTriangle(int s1, int s2, int s3) {
        return (s1 + s2 > s3) && (s1 + s3 > s2) && (s2 + s3 > s1);
    }


    //methods
    public double calculateArea() {
        double s = calculatePerimeter() / 2.0; // Semi-perimeter
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    public int calculatePerimeter() {
        return side1 + side2 + side3;
    }

    public Triangle resize(double ratio) {
        int newSide1 = (int) Math.round(side1 * ratio);
        int newSide2 = (int) Math.round(side2 * ratio);
        int newSide3 = (int) Math.round(side3 * ratio);
        return new Triangle(newSide1, newSide2, newSide3);
    }

    @Override
    public String toString() {
        return "Triangle(" + side1 + ", " + side2 + ", " + side3 + ")";
    }

    public int getSide1() {
        return side1;
    }

    public int getSide2() {
        return side2;
    }


    public int getSide3() {
        return side3;
    }
}
