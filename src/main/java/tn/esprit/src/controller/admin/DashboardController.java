package tn.esprit.src.controller.admin;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import tn.esprit.src.Application;
import tn.esprit.src.controller.LoginController;
import tn.esprit.src.controller.dossier.DossierManagementController;
import tn.esprit.src.controller.offre.OffreManagementController;
import tn.esprit.src.controller.societe.EventManagementController;
import tn.esprit.src.entities.Logs;
import tn.esprit.src.entities.Profile;
import tn.esprit.src.entities.ProfileAdmin;
import tn.esprit.src.entities.User;
import tn.esprit.src.service.AdminProfileService;
import tn.esprit.src.service.LogsService;
import tn.esprit.src.service.ProfileService;
import tn.esprit.src.utils.UserUtils;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

public class DashboardController implements Initializable {


    //-----------------------------------------------------------------------------------------
    @FXML
    private Label idUser,GestionEventLabelDashBord ;
    @FXML
    private Label profileLabelDashBord ;
    @FXML
    private Label GestionUtilisateurLabelDashBord ;
    @FXML
    private AnchorPane selectedOption;
    @FXML
    private Label GestionCoursLabelDashBord;
    @FXML
    private AnchorPane lineairgradientdashbord;

    @FXML
    private Label GestionBibliothequeLabel,GestionMagasin,GestionCommande;

    @FXML
    private AnchorPane BibliothequeManagement;
    @FXML
    private FlowPane LogsFlowPane;
    @FXML
    private Rectangle pictureNavBarUser;

    @FXML
    private ScrollPane LogsScrollPane;

    @FXML
    private AnchorPane dashBordAnimation,CommandeManagement;
    @FXML
    private  AnchorPane DropDownMenuNavBar,EventManagment,MagasinManagement;

    @FXML
    private Circle circle;

    @FXML
    private  AnchorPane SettingsAnchorPane , ProfileContent ;

    @FXML
    private AnchorPane ModuleManagement;
    @FXML
    public AnchorPane UserManagement;
    @FXML
    ImageView pictureAdmin;
    @FXML
    Label nameAdmin;
    int receivedData;
    boolean StatusofDropDownMenu = false;

    Stage stage;

    Scene scene;

    AdminProfileService profileAdminController = new AdminProfileService();
    ProfileAdmin profileAdmin=new ProfileAdmin();
    ProfileService profileService = new ProfileService();
    UserUtils userUtils = new UserUtils();
    User userClass = new User();
    Profile profile = new Profile();
    public void setData(int data) throws IOException {
        this.receivedData=data;
        System.out.println("the data Recived is "+data);
        this.idUser.setText(String.valueOf(data));
        userClass = userUtils.getConnectedUser();
        profile =profileService.getProfileUser(data);
        profileAdmin=profileAdminController.getAdminData(profile);


        Image pictureAdmin1=new Image(profile.getPicture());

        this.nameAdmin.setText(profile.getFirstName()+" "+profile.getLastName());

        Image originalImage = new Image(profile.getPicture());
        ImagePattern imagePattern = new ImagePattern(originalImage);
        circle.setFill(imagePattern);
        pictureNavBarUser.setFill(imagePattern);
        LogsScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        LogsScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        LogsService logsService = new LogsService();
        ArrayList<Logs> logsList = new ArrayList<>();
        logsList=logsService.getLogsByUser(data);

        LogsFlowPane.getChildren().clear();
        for (int i = 0 ;i<logsList.size();i++)
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/CardLogs.fxml"));
            AnchorPane pane = loader.load();
            CardLogsController cardUserController = loader.getController();
            cardUserController.setDataCardLogs(logsList.get(i));
            System.out.println(logsList.get(i).getDescription2());
            LogsFlowPane.getChildren().add(pane);
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        DropDownMenuNavBar.setVisible(false);
        DropDownMenuNavBar.toFront();
        pictureNavBarUser.setStroke(null);

        CommandeManagement.setVisible(false);

    }

    // This function is supposed to pass on it  a label so you can make the animation !
    public void SwitchDashboardOption(Label option ){
        Timeline timeline = new Timeline();
        dashBordAnimation.setPrefWidth(0);
        dashBordAnimation.setLayoutX(-10);
        lineairgradientdashbord.setPrefWidth(0);
        Timeline secondAnimation = new Timeline();
        KeyFrame keyFrame1 = new KeyFrame(Duration.ZERO,
                new KeyValue(dashBordAnimation.layoutXProperty(), -10),
                new KeyValue(dashBordAnimation.layoutYProperty(), option.getLayoutY()),
                new KeyValue(lineairgradientdashbord.prefWidthProperty(), 0),
                new KeyValue(lineairgradientdashbord.opacityProperty(),0.2),
                new KeyValue(selectedOption.prefWidthProperty(), 0));

        KeyFrame keyFrame2 = new KeyFrame(Duration.seconds(0.1),
                new KeyValue(dashBordAnimation.prefWidthProperty(),256),
                new KeyValue(dashBordAnimation.layoutXProperty(), -5),
                new KeyValue(dashBordAnimation.layoutYProperty(), option.getLayoutY()),
                new KeyValue(lineairgradientdashbord.prefWidthProperty(), 256),
                new KeyValue(lineairgradientdashbord.opacityProperty(),0.05),
                new KeyValue(selectedOption.prefWidthProperty(), 8)

        );
        secondAnimation.getKeyFrames().addAll(keyFrame1, keyFrame2);

        secondAnimation.play();
        // timeline.play();


    }
    @FXML
    public void SwitchToGestionUtilsateur(MouseEvent eventt){

        SwitchDashboardOption(GestionUtilisateurLabelDashBord);

        try {
            ProfileContent.setVisible(false);
            SettingsAnchorPane.setVisible(false);
            UserManagement.setVisible(true);
            EventManagment.setVisible(false);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/UserManagment.fxml"));
            AnchorPane pane= FXMLLoader.load(getClass().getResource("/GUI/DashboardAdmin/Admin/UserManagment.fxml"));
            loader.load();

            UserManagementController userManagementController = loader.getController();
            UserManagement.getChildren().setAll(pane);
            userManagementController.setData();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    @FXML
    public void SwitchToProfile(MouseEvent event)
    {
        SwitchDashboardOption(profileLabelDashBord);
        ProfileContent.setVisible(true);
        SettingsAnchorPane.setVisible(false);
        UserManagement.setVisible(false);
        EventManagment.setVisible(false);
    }


    @FXML
    public void SwitchToEvent(MouseEvent event) throws IOException {
        SwitchDashboardOption(GestionEventLabelDashBord);

        ProfileContent.setVisible(false);
        SettingsAnchorPane.setVisible(false);
        UserManagement.setVisible(false);
        EventManagment.setVisible(true);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Societe/E-eventManagment.fxml"));
        AnchorPane pane= FXMLLoader.load(getClass().getResource("/GUI/DashboardAdmin/Societe/E-eventManagment.fxml"));
        loader.load();

        EventManagementController eventManagement = loader.getController();
        EventManagment.getChildren().setAll(pane);
        eventManagement.initialize();
    }

    public void SwitchToOffre() throws IOException {

        SwitchDashboardOption(GestionEventLabelDashBord);
        ProfileContent.setVisible(false);
        SettingsAnchorPane.setVisible(false);
        UserManagement.setVisible(false);
        EventManagment.setVisible(true);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Offre/OffreManagment.fxml"));
        AnchorPane pane= FXMLLoader.load(getClass().getResource("/GUI/DashboardAdmin/Offre/OffreManagment.fxml"));
        loader.load();
        EventManagment.getChildren().clear();
        OffreManagementController offreManagment = loader.getController();
        EventManagment.getChildren().setAll(pane);
        offreManagment.initialize();
    }

    @FXML
    public void ActivateDropDownMenuNavBar(MouseEvent event){
        if(!StatusofDropDownMenu)
        {DropDownMenuNavBar.setVisible(false);
            StatusofDropDownMenu=true;}
        else if(StatusofDropDownMenu) {
            DropDownMenuNavBar.setVisible(true);
            StatusofDropDownMenu=false;
        }

    }
    @FXML
    public void logout(MouseEvent event) throws IOException, BackingStoreException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/loginAdmin/loginPage.fxml"));
        Parent root = loader.load();
        LoginController loginController=loader.getController();
        Preferences preferences = Preferences.userNodeForPackage(Application.class);
        UserUtils userUtils1 = new UserUtils();
        UserUtils.ConnectedUser= userUtils1.clearUser();
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root, 1366, 786);
        stage.setScene(scene);
        stage.show();



    }

    @FXML
    private void pickImage(javafx.scene.input.MouseEvent event) {
        final String serverImgPath = "C:/xampp/htdocs/img/"; // Server directory path
        final String localhostImgUrl = "http://127.0.0.1/img/"; // URL prefix for localhost
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Image File");
        // Set the file chooser to filter only image files
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Image files", "*.jpg", "*.jpeg", "*.png", "*.gif");
        fileChooser.getExtensionFilters().add(extFilter);

        // Show the file chooser dialog
        File selectedFile = fileChooser.showOpenDialog(new Stage());

        if (selectedFile != null) {
            try {
                // Construct the destination path on the server
                String formattedFileName = selectedFile.getName().replaceAll(" ", "%20");
                String destinationPath = serverImgPath + formattedFileName;
                File destinationFile = new File(destinationPath);
                if (destinationFile.exists()) {
                    // If the file exists, delete it
                    destinationFile.delete();
                }
                // Copy the selected file to the server directory
                Files.copy(selectedFile.toPath(), Paths.get(destinationPath), StandardCopyOption.REPLACE_EXISTING);

                // Construct the URL for the image
                String imageUrl = localhostImgUrl + formattedFileName;

                // Store the image URL in the database
                Profile profile = new Profile(userClass.getIdUser(), imageUrl);
                profileService.UpdatePictureUser(profile);

                // Display the image on the UI (if needed)
                Image originalImage = new Image(selectedFile.toURI().toString());
                ImagePattern imagePattern = new ImagePattern(originalImage);
                circle.setFill(imagePattern);
                LogsService logsService = new LogsService();
                ArrayList<Logs> logsList = new ArrayList<>();
                logsList=logsService.getLogsByUser(UserUtils.ConnectedUser.getIdUser());
                LogsFlowPane.getChildren().clear();
                for (int i = 0 ;i<logsList.size();i++)
                {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/CardLogs.fxml"));
                    AnchorPane pane = loader.load();
                    CardLogsController cardUserController = loader.getController();
                    cardUserController.setDataCardLogs(logsList.get(i));
                    System.out.println(logsList.get(i).getDescription2());
                    LogsFlowPane.getChildren().add(pane);
                }
                pictureNavBarUser.setFill(imagePattern);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    private Image resizeImage(Image image, double width, double height) {
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        ImagePattern imagePattern=new ImagePattern(image);
        circle.setFill(imagePattern);
        imageView.setStyle("-fx-background-radius:10 10 10 10 ; -fx-border-radius: 10 10 10 10;");
        imageView.setPreserveRatio(true); // Maintain aspect ratio
        return imageView.snapshot(null, null);
    }
    @FXML
    public void Settings(MouseEvent event) throws IOException{
        try {
            ProfileContent.setVisible(false);
            MagasinManagement.setVisible(false);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/Settings.fxml"));
            AnchorPane pane= FXMLLoader.load(getClass().getResource("/GUI/DashboardAdmin/Admin/Settings.fxml"));
            SettingsAnchorPane.setVisible(true);
            loader.load();
            SettingsController settingsController = loader.getController();


            SettingsAnchorPane.getChildren().setAll(pane);
            settingsController.setData(receivedData);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void SwitchToDossier() throws IOException {

        SwitchDashboardOption(GestionEventLabelDashBord);
        ProfileContent.setVisible(false);
        SettingsAnchorPane.setVisible(false);
        UserManagement.setVisible(false);
        EventManagment.setVisible(true);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Dossier/DossierManagement.fxml"));
        AnchorPane pane= FXMLLoader.load(getClass().getResource("/GUI/DashboardAdmin/Dossier/DossierManagement.fxml"));
        loader.load();
        EventManagment.getChildren().clear();
        DossierManagementController controller = loader.getController();
        EventManagment.getChildren().setAll(pane);
        controller.initialize();
    }



}
