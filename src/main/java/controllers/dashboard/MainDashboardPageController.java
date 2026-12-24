package controllers.dashboard;

import controllers.member.ManageMemberController;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.IssueDto;
import scene.SceneManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class MainDashboardPageController implements Initializable {

    private final MainDashboardController dashboardController = new MainDashboardController();

    @FXML
    private Button btnAddBook;

    @FXML
    private Button btnBorrowHistory;

    @FXML
    private Button btnIssueBook;

    @FXML
    private Button btnLogOut;

    @FXML
    private Button btnManageMembers;

    @FXML
    private Button btnReturnBook;

    @FXML
    private Button btnSignIn;

    @FXML
    private TableColumn<IssueDto, String> colmBookName;

    @FXML
    private TableColumn<IssueDto, LocalDate> colmBorrowDt;

    @FXML
    private TableColumn<IssueDto, String> colmCustomerName;

    @FXML
    private TableColumn<IssueDto, LocalDate> colmDueDt;

    @FXML
    private Label lblBorrowedBookCount;

    @FXML
    private Label lblOverDueCount;

    @FXML
    private Label lblTotalBookCount;

    @FXML
    private Label lblTotalMemberCount;

    @FXML
    private TableView<IssueDto> tblDashboard;



    @FXML
    void btnAddBookOnAction(ActionEvent event) {

        SceneManager.switchPgae("/view/adding/add_books_page.fxml");
    }

    @FXML
    void btnBorrowHistoryOnAction(ActionEvent event) {

        SceneManager.switchPgae("/view/borrowing_history_page.fxml");
    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {

        SceneManager.switchPgae("/view/issue_booK_page.fxml");
    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

        SceneManager.switchPgae("/view/login/login_page.fxml");
    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {

        SceneManager.switchPgae("/view/manage_members_page.fxml");
    }

    @FXML
    void btnReturnBookOnAction(ActionEvent event) {

        SceneManager.switchPgae("/view/return_book_page.fxml");
    }

    @FXML
    void btnSignInOnAction(ActionEvent event) {


    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {


        lblTotalBookCount.setText(String.valueOf(MainDashboardController.getInstance().bookCount()));
        lblTotalMemberCount.setText(String.valueOf(MainDashboardController.getInstance().memberCount()));
        lblBorrowedBookCount.setText(String.valueOf(MainDashboardController.getInstance().borrowedBookCount()));
        lblOverDueCount.setText(String.valueOf(MainDashboardController.getInstance().overDueBookCount()));

        colmBookName.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        colmCustomerName.setCellValueFactory(new PropertyValueFactory<>("memberName"));
        colmBorrowDt.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        colmDueDt.setCellValueFactory(new PropertyValueFactory<>("dueDate"));

        List<IssueDto> tableList = MainDashboardController.getInstance().getTableData();
        tblDashboard.getItems().setAll(tableList);

    }
}
