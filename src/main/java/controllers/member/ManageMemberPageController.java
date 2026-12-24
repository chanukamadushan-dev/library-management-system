package controllers.member;

import entity.MemberEntity;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.MemberDto;
import scene.SceneManager;

import java.util.List;


public class ManageMemberPageController {

    ManageMemberController memberController = ManageMemberController.getInstance();


    private MemberEntity selectedMember;
    @FXML
    private Button btnDeleteMember;

    @FXML
    public Button btnMemberRegister;

    @FXML
    private Button btnSearchMember;

    @FXML
    private Button btnUpdateMember;

    @FXML
    private TableColumn<MemberDto, String> colmAddress;

    @FXML
    private TableColumn<MemberDto, String> colmEmail;

    @FXML
    private TableColumn<MemberDto, String> colmMemberId;

    @FXML
    private TableColumn<MemberDto, String> colmMemberName;

    @FXML
    private TableColumn<MemberDto, String> colmPhoneNumber;

    @FXML
    private TableView<MemberEntity> tblMemberDetails;

    @FXML
    private TextField txtMemberAddress;

    @FXML
    private TextField txtMemberID;

    @FXML
    private TextField txtMemberMail;

    @FXML
    private TextField txtMemberName;

    @FXML
    private TextField txtMemberPhone;

    @FXML
    private TextField txtSearchMember;

    @FXML
    public void initialize() {
        colmMemberId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colmMemberName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colmEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colmPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colmAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        List<MemberEntity> members = ManageMemberController.getInstance().getAllMembers();
        tblMemberDetails.getItems().setAll(members);

    }

    @FXML
    void txtMemberAddressOnAction(ActionEvent event) {
        btnMemberRegisterOnAction(event);
    }

    @FXML
    void txtMemberIDOnAction(ActionEvent event) {
        txtMemberName.requestFocus();
    }

    @FXML
    void txtMemberMailOnAction(ActionEvent event) {
        txtMemberPhone.requestFocus();
    }

    @FXML
    void txtMemberNameOnAction(ActionEvent event) {
        txtMemberMail.requestFocus();
    }

    @FXML
    void txtMemberPhoneOnAction(ActionEvent event) {
        txtMemberAddress.requestFocus();
    }

    @FXML
    void txtSearchMemberOnAction(ActionEvent event) {
        btnSearchMemberOnAction(event);
    }

    @FXML
    void clearField() {
        txtMemberID.clear();
        txtMemberName.clear();
        txtMemberAddress.clear();
        txtMemberMail.clear();
        txtMemberPhone.clear();
    }

    @FXML
    void btnDeleteMemberOnAction(ActionEvent event) {
        ManageMemberController.getInstance().deleteMember(txtSearchMember.getText());
        clearField();
        initialize();
    }

    @FXML
    void btnSearchMemberOnAction(ActionEvent event) {

        String id = txtSearchMember.getText();
        if (!(txtSearchMember.getText().isEmpty())) {
            MemberEntity member = ManageMemberController.getInstance().searchMember(id);

            if(member == null){
                showError("This id not registered");
            }
            ObservableList<MemberEntity> list = FXCollections.observableArrayList();

            list.add(member);

            tblMemberDetails.setItems(list);

            txtMemberID.setText(member.getId());
            txtMemberName.setText(member.getName());
            txtMemberMail.setText(member.getEmail());
            txtMemberPhone.setText(member.getPhone());
            txtMemberAddress.setText(member.getAddress());

        }else{
            showError("Please enter id");
        }
    }

    @FXML
    void btnUpdateMemberOnAction(ActionEvent event) {

        ManageMemberController.getInstance().updateMember(
                txtMemberID.getText(),
                txtMemberName.getText(),
                txtMemberMail.getText(),
                txtMemberPhone.getText(),
                txtMemberAddress.getText()
        );

        initialize();

    }

    public void btnClearFieldsOnAction(ActionEvent actionEvent) {
        clearField();
    }

    public void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Validation error");
        alert.setHeaderText("Invalid member details");
        alert.setContentText(message);

        alert.showAndWait();
    }

    public void btnMemberRegisterOnAction(ActionEvent actionEvent) {

        MemberEntity entity = new MemberEntity();

        String id = txtMemberID.getText().trim();
        String name = txtMemberName.getText().trim();
        String email = txtMemberMail.getText().trim();
        String number = txtMemberPhone.getText().trim();
        String address = txtMemberAddress.getText().trim();

        entity.setId(id);
        entity.setName(name);
        entity.setEmail(email);
        entity.setPhone(number);
        entity.setAddress(address);

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || number.isEmpty() || address.isEmpty()) {
            showError("Please fill all fields !");
            return;
        }

        if (memberController.searchMember(id) != null) {

            showError("This id already exists");
            txtMemberID.requestFocus();
            return;
        }

        if (!name.matches("[\\p{L} ]+")) {
            showError("Name can contain letters only");
            txtMemberName.requestFocus();
            return;
        }

        if (!number.matches("\\+?[0-9]+")) {
            showError("The phone number cannot contain letters");
            txtMemberPhone.requestFocus();
            return;
        }

        if (number.length() > 15) {
            showError("Phone number cannot exceed 20 characters");

            return;
        }
        memberController.addMember(entity);
        clearField();
        initialize();
    }

    public void btnBackToHomeOnAction(ActionEvent actionEvent) {

        SceneManager.switchPgae("/view/main_dashboard.fxml");
    }
}
