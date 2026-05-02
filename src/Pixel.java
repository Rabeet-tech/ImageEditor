// Encapsulates RGB values for a single point in the image
public class Pixel {
    private int r, g, b;

    public Pixel(int r, int g, int b) {
        this.r = clamp(r);
        this.g = clamp(g);
        this.b = clamp(b);
    }

    // Ensures RGB values stay within the valid 0-255 range
    private int clamp(int val) {
        return Math.max(0, Math.min(255, val));
    }

    public int getR() { return r; }
    public int getG() { return g; }
    public int getB() { return b; }

    public void setRGB(int r, int g, int b) {
        this.r = clamp(r);
        this.g = clamp(g);
        this.b = clamp(b);
    }
}