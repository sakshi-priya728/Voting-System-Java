package com.example.Voting.convertor.entity;

public class Candidate {
    private String candidateId;
    private String name;
    private String gender;
    private String emailId;
    private Address address;
    private Party partyName;
    private String constituency;
    private CrimeRecord crimeHistory; // Crime details object

    // Default Constructor
    public Candidate() {
        // if no crime, we set a default record
        this.crimeHistory = new CrimeRecord("No Crime Recorded", "-", "Clean Record");
    }

    // Parameterized Constructor
    public Candidate(String candidateId, String name, String gender, String emailId,
                     Address address, Party partyName, String constituency, CrimeRecord crimeHistory) {
        this.candidateId = candidateId;
        this.name = name;
        this.gender = gender;
        this.emailId = emailId;
        this.address = address;
        this.partyName = partyName;
        this.constituency = constituency;

        // If no crime record is provided, assign a default "clean" record
        if (crimeHistory == null) {
            this.crimeHistory = new CrimeRecord("No Crime Recorded", "-", "Clean Record");
        } else {
            this.crimeHistory = crimeHistory;
        }
    }

    // Getters and Setters
    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Party getPartyName() {
        return partyName;
    }

    public void setPartyName(Party partyName) {
        this.partyName = partyName;
    }

    public String getConstituency() {
        return constituency;
    }

    public void setConstituency(String constituency) {
        this.constituency = constituency;
    }

    public CrimeRecord getCrimeHistory() {
        return crimeHistory;
    }

    public void setCrimeHistory(CrimeRecord crimeHistory) {
        if (crimeHistory == null) {
            this.crimeHistory = new CrimeRecord("No Crime Recorded", "-", "Clean Record");
        } else {
            this.crimeHistory = crimeHistory;
        }
    }

    // For printing details
    @Override
    public String toString() {
        return "Candidate [candidateId=" + candidateId + ", name=" + name + ", gender=" + gender
                + ", emailId=" + emailId + ", address=" + address + ", partyName=" + partyName
                + ", constituency=" + constituency + ", crimeHistory=" + crimeHistory + "]";
    }
}
