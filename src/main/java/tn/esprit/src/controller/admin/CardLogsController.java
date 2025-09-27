package tn.esprit.src.controller.admin;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import tn.esprit.src.entities.Logs;
import tn.esprit.src.entities.Profile;
import tn.esprit.src.entities.User;
import tn.esprit.src.service.LogsService;
import tn.esprit.src.service.ProfileService;
import tn.esprit.src.service.UserService;
import tn.esprit.src.utils.UserUtils;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class CardLogsController implements Initializable {


    @FXML
    private Circle PictureUser;

    @FXML
    private Label action1;

    @FXML
    private Label action2;

    @FXML
    private Label date;

    @FXML
    private Label description1;

    @FXML
    private Label description2;

    @FXML
    private Label fullName;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        PictureUser.setStroke(null);
    }

    public void setDataCardLogs(Logs logs)
    {
        Profile profile = new Profile();
        ProfileService profileService = new ProfileService();
        User userClass = new User();
        UserService userService= new UserService();
        LogsService logsService = new LogsService();
        ArrayList<Logs> logsList = new ArrayList<>();
        logsList=logsService.getLogsByUser(UserUtils.ConnectedUser.getIdUser());
        profile=profileService.getProfileUser(logs.getIdUser());
        this.date.setText(logs.getDate().toString());
        Image image = new Image(profile.getPicture());
        ImagePattern imagePattern = new ImagePattern(image);
        this.PictureUser.setFill(imagePattern);
        this.fullName.setText(profile.getFirstName()+" "+profile.getLastName());
        this.description1.setText(logs.getDescription1());
        this.action1.setText(logs.getAction1());
        this.description2.setText(logs.getDescription2());
        this.action2.setText(logs.getAction2());

    }
}

