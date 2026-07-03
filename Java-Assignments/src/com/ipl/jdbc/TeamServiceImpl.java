package com.ipl.jdbc;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TeamServiceImpl implements TeamService {

	private TeamDao dao;

	public TeamServiceImpl(TeamDao dao) {
		this.dao = dao;
	}

	@Override
	public boolean addPlayer(Team t) {
		return dao.addPlayer(t);
	}

	@Override
	public Optional<Team> search(String name) {
		return dao.search(name);
	}

	@Override
	public Optional<Team> searchTeam(String tName) {
		return dao.searchTeam(tName);
	}

	@Override
	public List<Team> listTeam() {
		return dao.listTeam();
	}

	@Override
	public boolean removeTeam(String tName) throws TeamNotFoundException {
		if (dao.removeTeam(tName)) {
			return true;
		} else {
			throw new TeamNotFoundException("Management Exception: Team not found with name: " + tName);
		}
	}

	@Override
	public List<Team> findByRole(String role) {
		return dao.findByRole(role);
	}

	@Override
	public List<Team> listOrderByName() {
		return dao.listTeam().stream()
				.sorted((t1, t2) -> t1.getName().compareTo(t2.getName()))
				.collect(Collectors.toList());
	}

	@Override
	public List<Team> listOrderByTeamName() {
		return dao.listTeam().stream()
				.sorted((t1, t2) -> t1.getTeamName().compareTo(t2.getTeamName()))
				.collect(Collectors.toList());
	}
}