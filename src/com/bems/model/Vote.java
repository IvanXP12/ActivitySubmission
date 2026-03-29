package com.bems.model;

import java.sql.Timestamp;

public class Vote {
    private int voteId;
    private int voterId;
    private int candidateId;
    private String position;
    private Timestamp votedAt;

    public Vote() {}

    public Vote(int voterId, int candidateId, String position) {
        this.voterId = voterId;
        this.candidateId = candidateId;
        this.position = position;
    }

    // Getters and Setters
    public int getVoteId() {
        return voteId;
    }

    public void setVoteId(int voteId) {
        this.voteId = voteId;
    }

    public int getVoterId() {
        return voterId;
    }

    public void setVoterId(int voterId) {
        this.voterId = voterId;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Timestamp getVotedAt() {
        return votedAt;
    }

    public void setVotedAt(Timestamp votedAt) {
        this.votedAt = votedAt;
    }
}
