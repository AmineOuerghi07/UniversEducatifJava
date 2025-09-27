package tn.esprit.src.controller.societe;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import tn.esprit.src.controller.admin.DashboardController;
import tn.esprit.src.entities.Societe;
import tn.esprit.src.service.SocieteService;
import tn.esprit.src.utils.UserUtils;

import java.io.IOException;

public class PopUpAddSocieteController {

    @FXML
    private Button ajout_Button;

    @FXML
    private ImageView backgroundBlur;

    @FXML
    private Button cancelButton;

    @FXML
    private ImageView closeButton;

    @FXML
    private TextField desc_textArea;

    @FXML
    private TextField nom_textField;
    @FXML
    private AnchorPane PopUpAddSociete;

    @FXML
    void ClosepopUp(MouseEvent event) {
        PopUpAddSociete.setVisible(false);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/DashBord.fxml"));
            Parent root = loader.load();
            DashboardController dashboardController = loader.getController();
            UserUtils userUtils = new UserUtils();
            UserUtils.ConnectedUser = userUtils.getConnectedUser();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 1366, 786);
            stage.setScene(scene);
            stage.show();
            dashboardController.setData(UserUtils.ConnectedUser.getIdUser());
            dashboardController.SwitchToEvent(event);        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onAddButtonClick(MouseEvent event) {
        SocieteService serviceSociete = new SocieteService();
        //Alert a = new Alert(Alert.AlertType.INFORMATION);
        // a.setContentText("Societé a été Ajouter !");

        String nom = nom_textField.getText();
        String desc = desc_textArea.getText();

        Societe s = new Societe();

        s.setDesc(desc);
        s.setNom(nom);


        serviceSociete.add(s);
        //  a.show();


    }
    @FXML
    public void ClosepopUp(){

    }
}
