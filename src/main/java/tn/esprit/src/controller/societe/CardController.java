package tn.esprit.src.controller.societe;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import tn.esprit.src.controller.admin.DashboardController;
import tn.esprit.src.entities.Societe;
import tn.esprit.src.service.SocieteService;
import tn.esprit.src.utils.UserUtils;

import java.io.IOException;
import java.util.Optional;

public class CardController {


    @FXML
    private Label des_label;

    @FXML
    private Label nom_label;


    @FXML
    private AnchorPane card;

    Societe s;


    public void prepareCard()
    {
        DropShadow dropShadow = new DropShadow();
        dropShadow.setColor(javafx.scene.paint.Color.rgb(0, 0, 0, 0.2));
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(0);
        dropShadow.setOffsetY(5);
        card.setEffect(dropShadow);
        nom_label.setText(s.getNom());
        des_label.setText(s.getDesc());
    }
    public void setData(Societe s1)
    {
        s = s1;
    }

    public Societe getData()
    {
        return s;
    }

    @FXML
    public void updateButton(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        PopUpUpdateSocieteController.s = this.s;
        loader.setLocation(getClass().getResource("/GUI/DashboardAdmin/Societe/PopUpUpdateSociete.fxml"));
        Parent root = loader.load();
        PopUpUpdateSocieteController controller = loader.getController();
        Stage stage = new Stage();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.showAndWait();
        FXMLLoader loader1 = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/DashBord.fxml"));
        //AnchorPane pane= FXMLLoader.load(getClass().getResource("/GUI/DashboardAdmin/DashBord.fxml.fxml"));
        Parent root1 = loader1.load();
        DashboardController dashboardController = loader1.getController();
        dashboardController.setData(UserUtils.ConnectedUser.getIdUser());
        dashboardController.SwitchToEvent(event);
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root1, 1366, 786);

        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void supprimerButton(MouseEvent event) throws IOException {
        Alert a = new Alert(Alert.AlertType.NONE);
        Alert c = new Alert(Alert.AlertType.CONFIRMATION);
        c.setContentText("Supprimer ?");
        SocieteService serviceSociete = new SocieteService();
        Optional<ButtonType> option = c.showAndWait();
        if(option.get() == ButtonType.OK) {
            serviceSociete.delete(s);
            a.setAlertType(Alert.AlertType.INFORMATION);
            a.setContentText("Société supprimé !");
            a.show();
            Parent root;
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/DashboardAdmin/Admin/DashBord.fxml"));
            root = loader.load();
            DashboardController controller = loader.getController();
            controller.SwitchToEvent(event);
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }



}
