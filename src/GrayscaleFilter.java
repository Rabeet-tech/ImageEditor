// Converts color images into Black and White
public class GrayscaleFilter implements ImageFilter {
    @Override
    public void apply(ProcessedImage image) {
        
        // Notice we REMOVED the Pixel[][] pixels = ... line from here!

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                
                // We ask for the specific pixel right here using X and Y
                Pixel p = image.getPixel(x, y); 
                
                int avg = (p.getR() + p.getG() + p.getB()) / 3;
                p.setRGB(avg, avg, avg);
            }
        }
    }
}