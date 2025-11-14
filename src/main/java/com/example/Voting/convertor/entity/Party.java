package com.example.Voting.convertor.entity;

public class Party {
	private String partyName;
	private String partySymbol;
	private String partyLeader;
	private int establishedYear;
	public Party(String partyName, String partySymbol, String partyLeader, int establishedYear) {
		super();
		this.partyName = partyName;
		this.partySymbol = partySymbol;
		this.partyLeader = partyLeader;
		this.establishedYear = establishedYear;
	}
	public Party() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getPartyName() {
		return partyName;
	}
	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}
	public String getPartySymbol() {
		return partySymbol;
	}
	public void setPartySymbol(String partySymbol) {
		this.partySymbol = partySymbol;
	}
	public String getPartyLeader() {
		return partyLeader;
	}
	public void setPartyLeader(String partyLeader) {
		this.partyLeader = partyLeader;
	}
	public int getEstablishedYear() {
		return establishedYear;
	}
	public void setEstablishedYear(int establishedYear) {
		this.establishedYear = establishedYear;
	}
	@Override
	public String toString() {
		return "Party [partyName=" + partyName + ", partySymbol=" + partySymbol + ", partyLeader=" + partyLeader
				+ ", establishedYear=" + establishedYear + "]";
	}
	
	

}
