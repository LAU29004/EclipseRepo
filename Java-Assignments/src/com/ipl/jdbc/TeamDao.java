package com.ipl.jdbc;

import java.util.List;
import java.util.Optional;

public interface TeamDao {

	boolean addPlayer(Team t);
	
	Optional<Team> search(String name);
	
	Optional<Team> searchTeam(String Tname);
	
	List<Team> listTeam();
	
	boolean removeTeam(String Tname);
	
	List<Team> findByRole(String role);
}