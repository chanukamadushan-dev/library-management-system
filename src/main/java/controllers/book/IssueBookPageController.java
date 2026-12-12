package controllers.book;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import model.*;
import scene.SceneManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class IssueBookPageController implements Initializable {

    IssueBookController controller = new IssueBookController();

    @FXML
    private Button btnIssueBook;

    @FXML
    private ComboBox<BookDto> cmbSelectBook;

    @FXML
    private ComboBox<MemberDto> cmbSelectMember;

    @FXML
    public DatePicker dpIssueDate;

    @FXML
    public DatePicker dpDueDate;

    @FXML
    private void issueBook(){

    }


    @FXML
    void cmbSelectBookOnAction(ActionEvent event) {

    }

    @FXML
    void cmbSelectMemberOnAction(ActionEvent event) {

    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {

        BookDto selectedBook = cmbSelectBook.getValue();
        MemberDto selectedMember = cmbSelectMember.getValue();

        LocalDate borrowDate = dpIssueDate.getValue();
        LocalDate dueDate = dpDueDate.getValue();

        String bookId = selectedBook.getIsbn();
        String memberId = selectedMember.getMemberId();

        controller.IssueBook(
                bookId,
                memberId,
                borrowDate,
                dueDate
        );

        clearField();

    }

    public void clearField(){

        cmbSelectMember.setValue(null);
        cmbSelectBook.setValue(null);
        dpDueDate.setValue(null);
        dpIssueDate.setValue(null);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        cmbSelectBook.setItems(controller.getBookIdName());
        cmbSelectMember.setItems(controller.getMembeIdAndName());
    }

    public void btnBackToHomeOnAction(ActionEvent actionEvent) {

        SceneManager.switchPgae("/view/main_dashboard.fxml");
    }
}
