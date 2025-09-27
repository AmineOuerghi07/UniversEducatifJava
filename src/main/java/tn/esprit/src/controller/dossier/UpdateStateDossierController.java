package tn.esprit.src.controller.dossier;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ChoiceBox;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import tn.esprit.src.entities.Dossier;
import tn.esprit.src.entities.User;
import tn.esprit.src.service.DossierService;
import tn.esprit.src.service.UserService;

import java.sql.SQLException;

public class UpdateStateDossierController {

    public static Dossier d;


    @FXML
    private ChoiceBox<String> StateDossier;

    @FXML
    public void initialize()
    {
        StateDossier.getItems().addAll("Refusé", "Accepté");

    }

    @FXML
    public void updateButton(MouseEvent event)
    {
        DossierService serviceDossier = new DossierService();
        d.setStatus(StateDossier.getValue());
        serviceDossier.update(d);

        User user = new User();
        UserService service = new UserService();
        try {
            user = service.getUserById(d.getIdUser());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

}
