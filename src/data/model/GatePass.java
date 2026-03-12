package data.model;

import java.time.LocalDateTime;

public class GatePass {
    private String gatePassCose;


    private Integer gatePassId;
    private int residentId;
    private int visitorId;
    private String purposeOfVisitation;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime expirationDate;
    private boolean isValid = true;


    public String getGatePassCose() {
        return gatePassCose;
    }

    public void setGatePassCose(String gatePassCose) {
        this.gatePassCose = gatePassCose;
    }
    public String getPurposeOfVisitation() {
        return purposeOfVisitation;
    }

    public void setPurposeOfVisitation(String purposeOfVisitation) {
        this.purposeOfVisitation = purposeOfVisitation;
    }


    public Integer getGatePassId() {
        return gatePassId;
    }

    public void setGatePassId(Integer gatePassId) {
        this.gatePassId = gatePassId;
    }

    public int getResidentId() {
        return residentId;
    }

    public void setResidentId(int residentId) {
        this.residentId = residentId;
    }

    public int getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(int visitorId) {
        this.visitorId = visitorId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public void setDuration(int duration) {
    }
}
