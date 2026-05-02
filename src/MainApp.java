import javafx.application.Application;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.io.File;

public class MainApp extends Application {
    private ProcessedImage absoluteOriginal; // The untouchable master copy
    private ProcessedImage originalImage;    // The working backup (holds permanent filters)
    private ProcessedImage currentImage;     // The actively displayed image
    private ImageView imageView;
    private Label summaryLabel;
    private Slider brightnessSlider;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("SpectraJ - Digital Image Manipulation Tool");

        imageView = new ImageView();
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(600);
        imageView.setFitHeight(400);

        summaryLabel = new Label("No Image Loaded");
        
        Button btnOpen = new Button("Open Image");
        Button btnSave = new Button("Save Image");
        Button btnReset = new Button("Reset Image");
        
        Button btnGrayscale = new Button("Apply Grayscale");
        Button btnSepia = new Button("Apply Sepia");
        Button btnInvert = new Button("Apply Invert");
        Button btnFlip = new Button("Flip Horizontal");

        Label sliderLabel = new Label("Brightness:");
        brightnessSlider = new Slider(-255, 255, 0);
        brightnessSlider.setShowTickLabels(true);
        brightnessSlider.setShowTickMarks(true);
        brightnessSlider.setMajorTickUnit(50);

        // Non-destructive slider adjustment
        brightnessSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (originalImage != null) {
                currentImage = new ProcessedImage(originalImage);
                new BrightnessFilter(newVal.intValue()).apply(currentImage);
                updateDisplay();
            }
        });

        btnOpen.setOnAction(e -> openImage(primaryStage));
        btnSave.setOnAction(e -> saveImage(primaryStage));
        
        btnReset.setOnAction(e -> {
            if (absoluteOriginal != null) {
                originalImage = new ProcessedImage(absoluteOriginal);
                currentImage = new ProcessedImage(absoluteOriginal);
                brightnessSlider.setValue(0);
                updateDisplay();
            }
        });

        btnGrayscale.setOnAction(e -> applyPermanentFilter(new GrayscaleFilter()));
        btnSepia.setOnAction(e -> applyPermanentFilter(new SepiaFilter()));
        btnInvert.setOnAction(e -> applyPermanentFilter(new InvertFilter()));
        btnFlip.setOnAction(e -> applyPermanentFilter(new FlipTransformation()));

        VBox controls = new VBox(10, btnOpen, btnSave, btnReset, new Separator(), 
                                 btnGrayscale, btnSepia, btnInvert, btnFlip, new Separator(),
                                 sliderLabel, brightnessSlider, new Separator(), 
                                 summaryLabel);
        controls.setPadding(new Insets(15));
        controls.setPrefWidth(200);

        BorderPane root = new BorderPane();
        root.setCenter(imageView);
        root.setRight(controls);

        Scene scene = new Scene(root, 850, 550);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void openImage(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.jpg", "*.png"));
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            try {
                absoluteOriginal = new ProcessedImage(file);
                originalImage = new ProcessedImage(absoluteOriginal); 
                currentImage = new ProcessedImage(originalImage); 
                brightnessSlider.setValue(0);
                updateDisplay();
            } catch (Exception ex) {
                ex.printStackTrace();
                summaryLabel.setText("Error loading image.");
            }
        }
    }

    private void saveImage(Stage stage) {
        if (currentImage == null) return;
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Image", "*.png"));
        File file = fileChooser.showSaveDialog(stage);
        
        if (file != null) {
            try {
                ImageIO.write(currentImage.toBufferedImage(), "png", file);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private void applyPermanentFilter(ImageFilter filter) {
        if (currentImage != null) {
            filter.apply(currentImage);
            originalImage = new ProcessedImage(currentImage); 
            brightnessSlider.setValue(0); 
            updateDisplay();
        }
    }

    private void updateDisplay() {
        imageView.setImage(SwingFXUtils.toFXImage(currentImage.toBufferedImage(), null));
        summaryLabel.setText(currentImage.getSummary());
    }

    public static void main(String[] args) {
        launch(args);
    }
}