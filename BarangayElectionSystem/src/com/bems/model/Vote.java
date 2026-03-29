package com.bems.model;

import java.sql.Timestamp;

public class Vote {
    private int id;
    private int voterId;
    private int candidateId;
    private Timestamp votedAt;

    public Vote() {}

    public Vote(int voterId, int candidateId) {
        this.voterId = voterId;
        this.candidateId = candidateId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getVoterId() { return voterId; }
    public void setVoterId(int voterId) { this.voterId = voterId; }

    public int getCandidateId() { return candidateId; }
    public void setCandidateId(int candidateId) { this.candidateId = candidateId; }

    public Timestamp getVotedAt() { return votedAt; }
    public void setVotedAt(Timestamp votedAt) { this.votedAt = votedAt; }
}
