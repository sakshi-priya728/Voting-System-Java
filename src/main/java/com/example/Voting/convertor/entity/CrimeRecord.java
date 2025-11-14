package com.example.Voting.convertor.entity;

public class CrimeRecord {
    private String crimeType;
    private String year;
    private String status; // e.g., "Pending", "Convicted", "Cleared"

    // Default constructor
    public CrimeRecord() {}

    // Parameterized constructor
    public CrimeRecord(String crimeType, String year, String status) {
        this.crimeType = crimeType;
        this.year = year;
        this.status = status;
    }

    // Getters and Setters
    public String getCrimeType() {
        return crimeType;
    }

    public void setCrimeType(String crimeType) {
        this.crimeType = crimeType;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Optional but useful: for printing details easily
    @Override
    public String toString() {
        return "CrimeRecord [crimeType=" + crimeType + ", year=" + year + ", status=" + status + "]";
    }
}
