package com.osher.model;

import java.sql.Timestamp;

public class Certificate {
    private int certificateId;
    private int registrationId;
    private String certificateType; // 'NONE', 'E_CERT', 'HARDCOPY'
    private Timestamp issuedAt;

    public Certificate() {}

    public int getCertificateId() { return certificateId; }
    public void setCertificateId(int certificateId) { this.certificateId = certificateId; }

    public int getRegistrationId() { return registrationId; }
    public void setRegistrationId(int registrationId) { this.registrationId = registrationId; }

    public String getCertificateType() { return certificateType; }
    public void setCertificateType(String certificateType) { this.certificateType = certificateType; }

    public Timestamp getIssuedAt() { return issuedAt; }
    public void setIssuedAt(Timestamp issuedAt) { this.issuedAt = issuedAt; }
}
