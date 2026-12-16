package controllers.book;

import entity.IssueBookEntity;
import entity.MemberEntity;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import model.IssueDto;
import model.MemberDto;
import scene.SceneManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class RerturnBookPageController implements Initializable {

    ReturnBookController controller = new ReturnBookController();


    @FXML
    private Button btnReturn;

    @FXML
    private Button btnSearch;

    @FXML
    private ComboBox<IssueDto> cmbSearchbyBook;

    @FXML
    private Label lblBorrowedDate;

    @FXML
    private Label lblDueDate;

    @FXML
    private Label lblMemberID;

    @FXML
    private Label lblMemberName;

    @FXML
    void btnReturnOnAction(ActionEvent event) {

        IssueDto selectedIssue = cmbSearchbyBook.getValue();

        int borrowId = selectedIssue.getBorrowId();
        LocalDate returnDate = LocalDate.now();

        controller.setDate(
                borrowId,
                returnDate
        );
        clearFields();
//       cmbSearchbyBook.setItems(controller.getBorrowData());
        List<IssueDto> member = controller.getBorrowData();
        cmbSearchbyBook.getItems().setAll(member);
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        selectBook();
    }

    @FXML
    void cmbSearchbyBookOnAction(ActionEvent event) {


    }

    private void clearFields() {

        cmbSearchbyBook.setValue(null);

        lblMemberID.setText("");
        lblMemberName.setText("");
        lblBorrowedDate.setText("");
        lblDueDate.setText("");
    }


    @FXML
    private void selectBook() {

        IssueDto selcetedIssue = cmbSearchbyBook.getValue();

        if (selcetedIssue == null) {
            return;
        }
        lblMemberID.setText(selcetedIssue.getMemberId());
        lblMemberName.setText(selcetedIssue.getMemberName());
        lblBorrowedDate.setText(String.valueOf(selcetedIssue.getIssueDate()));
        lblDueDate.setText(String.valueOf((selcetedIssue.getDueDate())));


    }

    public void btnBackToHomeOnAction(ActionEvent actionEvent) {

        SceneManager.switchPgae("/view/main_dashboard.fxml");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        List<IssueDto> member = controller.getBorrowData();

        if (member != null) {
            cmbSearchbyBook.getItems().setAll(member);
        } else {
            System.out.println("Borrow data is NULL!");
        }
    }
}
