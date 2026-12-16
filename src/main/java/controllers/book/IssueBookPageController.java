package controllers.book;

import entity.BookEntity;
import entity.MemberEntity;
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
import java.util.List;
import java.util.ResourceBundle;

public class IssueBookPageController implements Initializable {


    IssueBookController controller = new IssueBookController();

    @FXML
    private Button btnIssueBook;

    @FXML
    private ComboBox<BookEntity> cmbSelectBook;

    @FXML
    private ComboBox<MemberEntity> cmbSelectMember;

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

        BookEntity selectedBook = cmbSelectBook.getValue();
        MemberEntity selectedMember = cmbSelectMember.getValue();

        LocalDate borrowDate = dpIssueDate.getValue();
        LocalDate dueDate = dpDueDate.getValue();

        String bookId = selectedBook.getIsbn();
        String memberId = selectedMember.getId();

        controller.IssueBook(
                memberId,
                bookId,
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

        List<BookEntity> book = controller.getBookIdAndName();
        cmbSelectBook.getItems().setAll(book);
        List<MemberEntity> member = controller.getMemberIdAndName();
        cmbSelectMember.getItems().setAll(member);
    }

    public void btnBackToHomeOnAction(ActionEvent actionEvent) {

        SceneManager.switchPgae("/view/main_dashboard.fxml");
    }
}
