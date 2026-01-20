package com.klu.model;

public class Member {

    private String memberId;
    private String name;
    private String phone;

    private String cardNo;
    private String issueDate;
    private String validTill;

    // setters (required for Spring)
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public void setValidTill(String validTill) {
        this.validTill = validTill;
    }

    public void print() {
        System.out.println(
            memberId + " | " + name + " | " + phone +
            " | Card: " + cardNo +
            " | Issue: " + issueDate +
            " | Valid Till: " + validTill
        );
    }
}
