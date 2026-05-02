public class BrightnessFilter implements ImageFilter {
    private int adjustmentValue;

    public BrightnessFilter(int adjustmentValue) {
        this.adjustmentValue = adjustmentValue;
    }

    @Override
    public void apply(ProcessedImage image) {
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Pixel p = image.getPixel(x, y);
                p.setRGB(p.getR() + adjustmentValue, 
                         p.getG() + adjustmentValue, 
                         p.getB() + adjustmentValue);
            }
        }
    }
}