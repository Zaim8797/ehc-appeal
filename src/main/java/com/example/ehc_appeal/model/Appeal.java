package com.example.ehc_appeal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hc_appeal")
public class Appeal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appeal_id")
    private Integer appealId;

    @Column(name = "eic_award_number")
    private String eicAwardNumber;

    @Column(name = "eic_case_number")
    private Integer eicCaseNumber;

    @Column(name = "high_court_case_number")
    private String highCourtCaseNumber;

    //getter
    public Integer getAppealId() {
        return appealId;
    }

    public String getEicAwardNumber() {
        return eicAwardNumber;
    }

    public Integer getEicCaseNumber() {
        return eicCaseNumber;
    }

    public String getHighCourtCaseNumber() {
        return highCourtCaseNumber;
    }

    //setter
    public void setAppealId(Integer appealId) {
        this.appealId = appealId;
    }

    public void setEicAwardNumber(String eicAwardNumber) {
        this.eicAwardNumber = eicAwardNumber;
    }

    public void setEicCaseNumber(Integer eicCaseNumber) {
        this.eicCaseNumber = eicCaseNumber;
    }

    public void setHighCourtCaseNumber(String highCourtCaseNumber) {
        this.highCourtCaseNumber = highCourtCaseNumber;
    }
}
