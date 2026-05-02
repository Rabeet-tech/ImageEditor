import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

// Stores the 2D array of pixels to manipulate the image
public class ProcessedImage {
    private Pixel[][] pixels;
    private int width;
    private int height;

    // Constructor 1: Loads from file
    public ProcessedImage(File file) throws Exception {
        BufferedImage img = ImageIO.read(file); 
        this.width = img.getWidth();
        this.height = img.getHeight();
        this.pixels = new Pixel[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;
                pixels[y][x] = new Pixel(r, g, b);
            }
        }
    }

    // Constructor 2: Deep Copy for Non-Destructive Editing
    public ProcessedImage(ProcessedImage source) {
        this.width = source.getWidth();
        this.height = source.getHeight();
        this.pixels = new Pixel[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Pixel p = source.getPixel(x, y);
                this.pixels[y][x] = new Pixel(p.getR(), p.getG(), p.getB());
            }
        }
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    // ---------------------------------------------------------
    // THESE ARE THE MISSING METHODS YOUR IDE IS LOOKING FOR:
    // ---------------------------------------------------------
    public Pixel getPixel(int x, int y) { 
        return pixels[y][x]; 
    }
    
    public void setPixel(int x, int y, Pixel p) { 
        pixels[y][x] = p; 
    }
    // ---------------------------------------------------------

    public String getSummary() {
        long totalPixels = (long) width * height;
        long totalBrightness = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Pixel p = pixels[y][x];
                totalBrightness += (p.getR() + p.getG() + p.getB()) / 3;
            }
        }
        int avgBrightness = (int) (totalBrightness / totalPixels);
        
        return String.format("Dimensions: %dx%d\nTotal Pixels: %d\nAvg Brightness: %d", 
                             width, height, totalPixels, avgBrightness);
    }

    public BufferedImage toBufferedImage() {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Pixel p = pixels[y][x];
                int rgb = (p.getR() << 16) | (p.getG() << 8) | p.getB();
                img.setRGB(x, y, rgb);
            }
        }
        return img;
    }
}