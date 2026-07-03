package com.ipl.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TeamDaoJdbcImpl implements TeamDao {

	@Override
	public boolean addPlayer(Team t) {
		String sql = "insert into teams values (?, ?, ?, ?)";

		try {
			Connection conn = JdbcFactory.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, t.getName());
			stmt.setString(2, t.getRole());
			stmt.setDouble(3, t.getBid());
			stmt.setString(4, t.getTeamName());

			stmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Optional<Team> search(String name) {
		String sql = "select * from teams where name='" + name + "'";

		try {
			Connection conn = JdbcFactory.getConnection();
			ResultSet rs = conn.createStatement().executeQuery(sql);
			Team t = null;
			if (rs.next()) {
				t = new Team();
				t.setName(rs.getString(1));
				t.setRole(rs.getString(2));
				t.setBid(rs.getDouble(3));
				t.setTeamName(rs.getString(4));
			}
			return Optional.ofNullable(t);
		} catch (SQLException e) {
			e.printStackTrace();
			return Optional.empty();
		}
	}

	@Override
	public Optional<Team> searchTeam(String tName) {
		String sql = "select * from teams where teamName='" + tName + "'";

		try {
			Connection conn = JdbcFactory.getConnection();
			ResultSet rs = conn.createStatement().executeQuery(sql);
			Team t = null;
			if (rs.next()) {
				t = new Team();
				t.setName(rs.getString(1));
				t.setRole(rs.getString(2));
				t.setBid(rs.getDouble(3));
				t.setTeamName(rs.getString(4));
			}
			return Optional.ofNullable(t);
		} catch (SQLException e) {
			e.printStackTrace();
			return Optional.empty();
		}
	}

	@Override
	public List<Team> listTeam() {
		String sql = "select * from teams";
		List<Team> teams = new ArrayList<Team>();

		try {
			Connection conn = JdbcFactory.getConnection();
			ResultSet rs = conn.createStatement().executeQuery(sql);

			while (rs.next()) {
				Team t = new Team();
				t.setName(rs.getString(1));
				t.setRole(rs.getString(2));
				t.setBid(rs.getDouble(3));
				t.setTeamName(rs.getString(4));
				teams.add(t);
			}
			return teams;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public boolean removeTeam(String tName) {
		String sql = "delete from teams where teamName='" + tName + "'";

		try {
			Connection conn = JdbcFactory.getConnection();
			Statement stmt = conn.createStatement();
			stmt.executeUpdate(sql);
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<Team> findByRole(String role) {
		String sql = "select * from teams where role = ?";
		List<Team> teams = new ArrayList<Team>();

		try {
			Connection conn = JdbcFactory.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, role);
			
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Team t = new Team();
				t.setName(rs.getString(1));
				t.setRole(rs.getString(2));
				t.setBid(rs.getDouble(3));
				t.setTeamName(rs.getString(4));
				teams.add(t);
			}
			return teams;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
}