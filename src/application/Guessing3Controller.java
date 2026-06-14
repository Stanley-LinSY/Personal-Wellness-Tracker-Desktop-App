package application;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class Guessing3Controller {
	@FXML
    private ImageView diving_img;

    @FXML
    private ImageView hockey_img;
    
    private ClickInfoWrapper clickInfoWrapper;
    
    // Setter for the ClickInfoWrapper
    public void setClickInfoWrapper(ClickInfoWrapper clickInfoWrapper) {
        this.clickInfoWrapper = clickInfoWrapper;
    }
    
    // This static method handles the initialization and returns the controller
    public static Guessing3Controller initializeGuessing3Controller(ClickInfoWrapper clickInfoWrapper) {
        try {
            FXMLLoader loader = new FXMLLoader(Guessing3Controller.class.getResource("Guessing3.fxml"));
            //Parent root = fxmlLoader.load();
            Guessing3Controller guessing3Controller = loader.getController();
            guessing3Controller.setClickInfoWrapper(clickInfoWrapper);
            
            return guessing3Controller;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
	@FXML
    public void goGuessing4Page() {
		// Make sure clickInfoWrapper is not null before using it
        if (clickInfoWrapper == null) {
            System.err.println("ClickInfoWrapper is null in Guessing3Controller.");
            return;
        }
        
		ClickInfo sequence = clickInfoWrapper.getClickInfo();
		
		boolean meatClicked = sequence.isMeatClicked();
	    //boolean vegetablesClicked = sequence.isVegetablesClicked();
	    
		diving_img.setOnMouseClicked(event -> {
            try {
            	sequence.setDivingClicked(true);
            	
            	if (meatClicked) {
            		loadGuessing4FXML("Guessing4_MD.fxml");
            	} else {
            		loadGuessing4FXML("Guessing4_VD.fxml");
            	}
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
		
		hockey_img.setOnMouseClicked(event -> {
            try {
            	sequence.setHockeyClicked(true);
            	if (meatClicked) {
            		loadGuessing4FXML("Guessing4_MH.fxml");
            	} else {
            		loadGuessing4FXML("Guessing4_VH.fxml");
            	}
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
		
		/*boolean meatClicked = sequence.isMeatClicked();
	    boolean vegetablesClicked = sequence.isVegetablesClicked();
	    boolean divingClicked = sequence.isDivingClicked();
	    boolean hockeyClicked = sequence.isHockeyClicked();
	    
	    String fxmlFile = "";

	    if (meatClicked && divingClicked) {
	        loadGuessing4FXML("Guessing4_MD.fxml");
	    } else if (meatClicked && hockeyClicked) {
	        loadGuessing4FXML("Guessing4_MH.fxml");
	    } else if (vegetablesClicked && divingClicked) {
	        loadGuessing4FXML("Guessing4_VD.fxml");
	    } else if (vegetablesClicked && hockeyClicked) {
	        loadGuessing4FXML("Guessing4_VH.fxml");
	    } else {
	        System.err.println("Invalid combination of clicks in Guessing3Controller.");
	        return;
	    }
	    
	    loadGuessing4FXML(fxmlFile);*/

	    /*
		diving_img.setOnMouseClicked(event -> {
            try {
            	sequence.setDivingClicked(true);

                Parent root = FXMLLoader.load(getClass().getResource("Guessing4_MD.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) diving_img.getScene().getWindow();
                stage.setScene(scene);
                
                stage.setTitle("Your AVATAR!");
    			stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
		
		hockey_img.setOnMouseClicked(event -> {
            try {
            	sequence.setHockeyClicked(true);

                Parent root = FXMLLoader.load(getClass().getResource("Guessing4_MD.fxml"));
                Scene scene = new Scene(root);
                Stage stage = (Stage) hockey_img.getScene().getWindow();
                stage.setScene(scene);
                
                stage.setTitle("Your AVATAR!");
    			stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });*/
    }
	
	private void loadGuessing4FXML(String fxmlFile) {
	    try {
	        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
	        Parent root = loader.load();
	        Guessing4ControllerInterface guessing4Controller = loader.getController();
	        guessing4Controller.setClickInfoWrapper(clickInfoWrapper);

	        Scene scene = new Scene(root);
	        Stage stage = (Stage) diving_img.getScene().getWindow();
	        stage.setScene(scene);

	        stage.setTitle("Your AVATAR!");
	        stage.show();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}