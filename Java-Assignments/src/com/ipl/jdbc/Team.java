package com.ipl.jdbc;

public class Team {
	private String name;      // Player Name
	private String role;      // Player Role (e.g., Batsman, Bowler)
	private double bid;       // Player Bid Price
	private String teamName;  // The Team they belong to
	
	public Team() {}

	public Team(String name, String role, double bid, String teamName) {
		this.name = name;
		this.role = role;
		this.bid = bid;
		this.teamName = teamName;
	}

	// Helper method for budget verification inside ServiceImpl
	public double getRemainingBudget() {
		// A placeholder check or threshold logic if required by implementation
		return 100000.0 - this.bid; 
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public double getBid() {
		return bid;
	}

	public void setBid(double bid) {
		this.bid = bid;
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	@Override
	public String toString() {
		return "Team [playerName=" + name + ", role=" + role + ", bid=" + bid + ", teamName=" + teamName + "]";
	}
}