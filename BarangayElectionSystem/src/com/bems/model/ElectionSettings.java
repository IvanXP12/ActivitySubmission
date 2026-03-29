package com.bems.model;

import java.sql.Timestamp;

public class ElectionSettings {
    private int id;
    private String electionTitle;
    private String electionStatus;
    private Timestamp openedAt;
    private Timestamp closedAt;

    public ElectionSettings() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getElectionTitle() { return electionTitle; }
    public void setElectionTitle(String electionTitle) { this.electionTitle = electionTitle; }

    public String getElectionStatus() { return electionStatus; }
    public void setElectionStatus(String electionStatus) { this.electionStatus = electionStatus; }

    public Timestamp getOpenedAt() { return openedAt; }
    public void setOpenedAt(Timestamp openedAt) { this.openedAt = openedAt; }

    public Timestamp getClosedAt() { return closedAt; }
    public void setClosedAt(Timestamp closedAt) { this.closedAt = closedAt; }

    public boolean isOpen() {
        return "OPEN".equalsIgnoreCase(electionStatus);
    }
}
