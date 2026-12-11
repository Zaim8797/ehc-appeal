
package com.example.ehc_appeal.model;

public class AwardCaseResponse {

    private Integer awardIndex;
    private String awardNumber;
    private Integer caseIndex;
    private String caseNumber;
    private String firstParty;
    private String oppParty;

    public Integer getAwardIndex() {
        return awardIndex;
    }

    public void setAwardIndex(Integer awardIndex) {
        this.awardIndex = awardIndex;
    }

    public String getAwardNumber() {
        return awardNumber;
    }

    public void setAwardNumber(String awardNumber) {
        this.awardNumber = awardNumber;
    }

    public Integer getCaseIndex() {
        return caseIndex;
    }

    public void setCaseIndex(Integer caseIndex) {
        this.caseIndex = caseIndex;
    }

    public String getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getFirstParty() {
        return firstParty;
    }

    public void setFirstParty(String firstParty) {
        this.firstParty = firstParty;
    }

    public String getOppParty() {
        return oppParty;
    }

    public void setOppParty(String oppParty) {
        this.oppParty = oppParty;
    }
}
