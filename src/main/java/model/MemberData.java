package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MemberData {
    private static ObservableList<MemberDto> memberList = FXCollections.observableArrayList();

    public static void addMembers(MemberDto member) {
        memberList.add(member);
    }

    public static MemberDto searchMember(String id) {
        for (MemberDto member : memberList) {
            if (member.getMemberId().equals(id)) {
                return member;
            }

        }
        return null;
    }
    public static ObservableList<MemberDto> getMemberList(){
        return memberList;
    }

    public static void deleteMember(MemberDto member) {
        memberList.remove(member);
    }
}
