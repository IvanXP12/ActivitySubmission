package com.bems.model;

import java.sql.Timestamp;

public class Candidate {
    private int id;
    private String fullName;
    private String position;
    private String partylist;
    private String photoPath;
    private String status;
    private Timestamp createdAt;
    private int voteCount;

    public Candidate() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getPartylist() { return partylist; }
    public void setPartylist(String partylist) { this.partylist = partylist; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public int getVoteCount() { return voteCount; }
    public void setVoteCount(int voteCount) { this.voteCount = voteCount; }
}
