package com.bems.model;

import java.sql.Timestamp;

public class Candidate {
    private int candidateId;
    private String name;
    private String position;
    private String partylist;
    private String agenda;
    private String photoPath;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private int voteCount;

    public Candidate() {}

    public Candidate(int candidateId, String name, String position, String partylist, String agenda, String photoPath) {
        this.candidateId = candidateId;
        this.name = name;
        this.position = position;
        this.partylist = partylist;
        this.agenda = agenda;
        this.photoPath = photoPath;
    }

    // Getters and Setters
    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPartylist() {
        return partylist;
    }

    public void setPartylist(String partylist) {
        this.partylist = partylist;
    }

    public String getAgenda() {
        return agenda;
    }

    public void setAgenda(String agenda) {
        this.agenda = agenda;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }
}
