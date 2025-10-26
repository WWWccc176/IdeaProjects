public class ColorHSL {
    // Instance variables (encapsulation)
    private int hue;
    private int saturation;
    private int luminance;

    // Public static constants
    public static final ColorHSL RED = new ColorHSL(0, 100, 50);
    public static final ColorHSL GREEN = new ColorHSL(120, 100, 50);
    public static final ColorHSL BLUE = new ColorHSL(240, 100, 50);

    /**
     * Standard constructor for ColorHSL.
     * @param hue The hue value (0-359).
     * @param saturation The saturation value (0-100).
     * @param luminance The luminance value (0-100).
     */
    public ColorHSL(int hue, int saturation, int luminance) {
        this.hue = hue;
        this.saturation = saturation;
        this.luminance = luminance;
    }

    /**
     * Checks if the ColorHSL object is a shade of gray.
     * A shade of gray is defined as having either saturation or luminance as 0%.
     * @return true if the color is grayscale, false otherwise.
     */
    public boolean isGrayscale() {
        return saturation == 0 || luminance == 0;
    }

    /**
     * Returns a string representation of the ColorHSL object.
     * The format is "(hue, saturation, luminance)".
     * @return A string representing the HSL values.
     */
    @Override
    public String toString() {
        return "(" + hue + ", " + saturation + ", " + luminance + ")";
    }

    // Getter methods (for encapsulation, although not explicitly asked for in the prompt, it's good practice)
    public int getHue() {
        return hue;
    }

    public int getSaturation() {
        return saturation;
    }

    public int getLuminance() {
        return luminance;
    }
}
