public class InvertFilter implements ImageFilter {
    @Override
    public void apply(ProcessedImage image) {
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Pixel p = image.getPixel(x, y);
                p.setRGB(255 - p.getR(), 255 - p.getG(), 255 - p.getB());
            }
        }
    }
}