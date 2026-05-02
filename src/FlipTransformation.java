// Reverses the order of pixels horizontally
public class FlipTransformation implements ImageFilter {
    @Override
    public void apply(ProcessedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        // Notice we REMOVED Pixel[][] pixels = image.getPixels();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width / 2; x++) {
                
                // 1. Get the pixel on the left side
                Pixel leftPixel = image.getPixel(x, y);
                
                // 2. Get the pixel on the right side
                Pixel rightPixel = image.getPixel(width - 1 - x, y);
                
                // 3. Swap them using our safe setPixel method!
                image.setPixel(x, y, rightPixel);
                image.setPixel(width - 1 - x, y, leftPixel);
            }
        }
    }
}