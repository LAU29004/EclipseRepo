package com.ipl.jdbc;

import java.util.List;
import java.util.Optional;

public interface TeamService {

	boolean addPlayer(Team t);
	
	Optional<Team> search(String name);
	
	Optional<Team> searchTeam(String Tname);
	
	List<Team> listTeam();
	
	boolean removeTeam(String Tname) throws TeamNotFoundException;
	
	List<Team> findByRole(String role);
	
	// Added this so TeamServiceImpl can cleanly override it
	List<Team> listOrderByName();
	
	List<Team> listOrderByTeamName();
}