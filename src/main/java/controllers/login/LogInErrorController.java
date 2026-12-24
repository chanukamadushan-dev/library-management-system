package controllers.login;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import scene.SceneManager;

public class LogInErrorController {
    public Button btnRetry;

    public void btnRtryOnAction(ActionEvent actionEvent) {
        SceneManager.switchPgae("/view/main_dashboard.fxml");
    }
}
