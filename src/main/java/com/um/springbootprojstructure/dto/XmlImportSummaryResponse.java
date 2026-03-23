package com.um.springbootprojstructure.dto;

import java.time.Instant;
import java.util.List;

public class XmlImportSummaryResponse {

    private int total;
    private int imported;
    private int skipped;
    private int rejected;

    private Instant timestamp;
    private List<XmlImportRecordResult> results;

    public XmlImportSummaryResponse() {}

    public XmlImportSummaryResponse(int total, int imported, int skipped, int rejected, Instant timestamp, List<XmlImportRecordResult> results) {
        this.total = total;
        this.imported = imported;
        this.skipped = skipped;
        this.rejected = rejected;
        this.timestamp = timestamp;
        this.results = results;
    }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public int getImported() { return imported; }
    public void setImported(int imported) { this.imported = imported; }

    public int getSkipped() { return skipped; }
    public void setSkipped(int skipped) { this.skipped = skipped; }

    public int getRejected() { return rejected; }
    public void setRejected(int rejected) { this.rejected = rejected; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }

    public List<XmlImportRecordResult> getResults() { return results; }
    public void setResults(List<XmlImportRecordResult> results) { this.results = results; }
}
