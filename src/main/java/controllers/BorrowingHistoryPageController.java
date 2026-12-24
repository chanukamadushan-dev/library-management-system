package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.IssueDto;
import scene.SceneManager;

import java.time.LocalDate;
import java.util.List;

public class BorrowingHistoryPageController {

    BorrowHistoryController borrowHistoryController = new BorrowHistoryController();

    @FXML
    private TableColumn<IssueDto, String> colmBookTitle;

    @FXML
    private TableColumn<IssueDto, LocalDate> colmDueDate;

    @FXML
    private TableColumn<IssueDto, LocalDate > colmIssueDate;

    @FXML
    private TableColumn<IssueDto, String> colmMemberID;

    @FXML
    private TableColumn<IssueDto, LocalDate> colmReturnDate;

    @FXML
    private TableColumn<IssueDto, String> colmStatus;

    @FXML
    private TableView<IssueDto> tblBorrowingHistory;

    @FXML
    public void initialize() {

        colmMemberID.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colmBookTitle.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        colmIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colmDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colmReturnDate.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colmStatus.setCellValueFactory(new PropertyValueFactory<>("status"));


        List<IssueDto> borrowing = borrowHistoryController.getData();
        tblBorrowingHistory.getItems().setAll(borrowing);

    }

    public void btnBackToHomeOnAction(ActionEvent actionEvent) {

        SceneManager.switchPgae("/view/main_dashboard.fxml");
    }
}
