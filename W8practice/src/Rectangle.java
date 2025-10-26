public class Rectangle {
    //fields
    private final int width;
    private final int height;

    //constructor
    public Rectangle(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be strictly positive.");
        }
        this.width = width;
        this.height = height;
    }

    //methods
    public int calculateArea() {
        return width * height;
    }

    public int calculatePerimeter() {
        return 2 * (width + height);
    }

    public Rectangle resize(double ratio) {
        int newWidth = (int) Math.round(width * ratio);
        int newHeight = (int) Math.round(height * ratio);
        return new Rectangle(newWidth, newHeight);
    }

    //Getter
    @Override
    public String toString() {
        return "Rectangle(width = " + width + ", height = " + height + ")";
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}

