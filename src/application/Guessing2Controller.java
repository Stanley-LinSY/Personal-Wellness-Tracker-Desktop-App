package application;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class Guessing2Controller {	
	@FXML
    private ImageView meat_img;

    @FXML
    private ImageView vegetables_img;
    
    // Create a property to store the shared object wrapper
    private ClickInfoWrapper ClickInfoWrapper;

    // Setter for the shared object wrapper
    public void setClickInfoWrapper(ClickInfoWrapper clickInfoWrapper) {
        this.ClickInfoWrapper = clickInfoWrapper;
    }
	
	// This static method handles the initialization and returns the controller
    public static Guessing2Controller initializeGuessing2Controller() {
        try {
            ClickInfo sequence = new ClickInfo();
            ClickInfoWrapper wrapper = new ClickInfoWrapper(sequence);

            FXMLLoader loader = new FXMLLoader(Guessing2Controller.class.getResource("Guessing2.fxml"));
            //Parent root = fxmlLoader.load();
            Guessing2Controller guessing2Controller = loader.getController();
            guessing2Controller.setClickInfoWrapper(wrapper);
            return guessing2Controller;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
	@FXML
    public void goGuessing3Page() {
		ClickInfo sequence = ClickInfoWrapper.getClickInfo();
		
		meat_img.setOnMouseClicked(event -> {
            try {
            	sequence.setMeatClicked(true);
            	
            	FXMLLoader loader = new FXMLLoader(getClass().getResource("Guessing3.fxml"));
                Parent root = loader.load();
                Guessing3Controller guessing3Controller = loader.getController();
                guessing3Controller.setClickInfoWrapper(ClickInfoWrapper); // Pass the ClickInfoWrapper to Guessing3Controller

                Scene scene = new Scene(root);
                Stage stage = (Stage) meat_img.getScene().getWindow();
                stage.setScene(scene);

                stage.setTitle("Diving or Hockey");
                stage.show();
                
                /*Parent root = FXMLLoader.load(getClass().getResource("Guessing3.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) meat_img.getScene().getWindow();
                stage.setScene(scene);
                
                stage.setTitle("Diving or Hockey");
    			stage.show();*/
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
		
		vegetables_img.setOnMouseClicked(event -> {
            try {
            	sequence.setVegetablesClicked(true);
            	
            	FXMLLoader loader = new FXMLLoader(getClass().getResource("Guessing3.fxml"));
                Parent root = loader.load();
                Guessing3Controller guessing3Controller = loader.getController();
                guessing3Controller.setClickInfoWrapper(ClickInfoWrapper); // Pass the ClickInfoWrapper to Guessing3Controller

                Scene scene = new Scene(root);
                Stage stage = (Stage) vegetables_img.getScene().getWindow();
                stage.setScene(scene);

                stage.setTitle("Diving or Hockey");
                stage.show();
                
                /*Parent root = FXMLLoader.load(getClass().getResource("Guessing3.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) vegetables_img.getScene().getWindow();
                stage.setScene(scene);
                
                stage.setTitle("Diving or Hockey");
    			stage.show();*/
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
