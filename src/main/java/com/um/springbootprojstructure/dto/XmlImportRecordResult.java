package com.um.springbootprojstructure.dto;

public class XmlImportRecordResult {
    private int index;
    private String email;
    private String publicRef;
    private String status; // IMPORTED, SKIPPED, REJECTED
    private String reason;

    public XmlImportRecordResult() {}

    public XmlImportRecordResult(int index, String email, String publicRef, String status, String reason) {
        this.index = index;
        this.email = email;
        this.publicRef = publicRef;
        this.status = status;
        this.reason = reason;
    }

    public int getIndex() { return index; }
    public void setIndex(int index) { this.index = index; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPublicRef() { return publicRef; }
    public void setPublicRef(String publicRef) { this.publicRef = publicRef; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
