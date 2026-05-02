// Converts image to a vintage Sepia tone
public class SepiaFilter implements ImageFilter {
    @Override
    public void apply(ProcessedImage image) {
        
        // Removed the old array access line here!

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                
                // Fetch the specific pixel safely using X and Y
                Pixel p = image.getPixel(x, y);
                
                int r = p.getR();
                int g = p.getG();
                int b = p.getB();
                
                int tr = (int)(0.393 * r + 0.769 * g + 0.189 * b);
                int tg = (int)(0.349 * r + 0.686 * g + 0.168 * b);
                int tb = (int)(0.272 * r + 0.534 * g + 0.131 * b);
                
                p.setRGB(tr, tg, tb);
            }
        }
    }
}