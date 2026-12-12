package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class IssueData {

    public static ObservableList<IssueDto> issueList = FXCollections.observableArrayList();

    public static ObservableList<IssueDto> getIssueList(){
        return issueList;
    }
}
