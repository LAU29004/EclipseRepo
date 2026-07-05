package com.ipl.jdbc;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.ipl.jdbc.TeamDao;
public class IplJdbcTest {

    private TeamDao teamDao;

    @BeforeEach
    public void setUp() throws Exception {
        teamDao = new TeamDaoJdbcImpl();
        
        // 1. Initialize/reset the test database state before every test.
        // Assumes JdbcFactory connects to a test database (e.g., H2 in-memory or a dedicated test DB).
        try (Connection conn = JdbcFactory.getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Re-create the table to guarantee an isolated state for each test run
            stmt.execute("DROP TABLE IF EXISTS teams");
            stmt.execute("CREATE TABLE teams (" +
                         "name VARCHAR(100), " +
                         "role VARCHAR(50), " +
                         "bid DOUBLE, " +
                         "teamName VARCHAR(100))");
            
            // Insert mock data for baseline retrieval tests
            stmt.execute("INSERT INTO teams VALUES ('MS Dhoni', 'Wicketkeeper', 12.0, 'CSK')");
            stmt.execute("INSERT INTO teams VALUES ('Virat Kohli', 'Batsman', 15.0, 'RCB')");
            stmt.execute("INSERT INTO teams VALUES ('Jasprit Bumrah', 'Bowler', 12.0, 'MI')");
        }
    }

    @Test
    public void testAddPlayer_Success() {
        Team newPlayer = new Team();
        newPlayer.setName("Rashid Khan");
        newPlayer.setRole("Bowler");
        newPlayer.setBid(15.0);
        newPlayer.setTeamName("GT");

        boolean result = teamDao.addPlayer(newPlayer);
        
        assertTrue(result, "Player should be added successfully");
        
        // Verify it actually hit the database
        Optional<Team> fetched = teamDao.search("Rashid Khan");
        assertTrue(fetched.isPresent());
        assertEquals("GT", fetched.get().getTeamName());
    }

    @Test
    public void testSearch_PlayerExists() {
        Optional<Team> player = teamDao.search("Virat Kohli");
        
        assertTrue(player.isPresent(), "Player should be found");
        assertEquals("Batsman", player.get().getRole());
        assertEquals(15.0, player.get().getBid());
    }

    @Test
    public void testSearch_PlayerDoesNotExist() {
        Optional<Team> player = teamDao.search("Unknown Player");
        
        assertFalse(player.isPresent(), "Non-existent player should return an empty Optional");
    }

    @Test
    public void testSearchTeam_TeamExists() {
        // searchTeam retrieves the first player matching that team name based on your implementation
        Optional<Team> teamPlayer = teamDao.searchTeam("CSK");
        
        assertTrue(teamPlayer.isPresent(), "Team data should be found");
        assertEquals("MS Dhoni", teamPlayer.get().getName());
    }

    @Test
    public void testListTeam() {
        List<Team> allPlayers = teamDao.listTeam();
        
        assertNotNull(allPlayers, "The returned list should not be null");
        assertEquals(3, allPlayers.size(), "Should return exactly 3 seed players");
    }

    @Test
    public void testRemoveTeam() {
        // Remove team 'MI' which has Jasprit Bumrah
        boolean removed = teamDao.removeTeam("MI");
        
        assertTrue(removed, "Team removal query execution should succeed");
        
        // Verify that the player belonging to 'MI' is gone
        Optional<Team> player = teamDao.search("Jasprit Bumrah");
        assertFalse(player.isPresent(), "Player from removed team should no longer exist");
    }

    @Test
    public void testFindByRole_MatchesFound() {
        List<Team> bowlers = teamDao.findByRole("Bowler");
        
        assertNotNull(bowlers);
        assertEquals(1, bowlers.size(), "Should find exactly 1 bowler (Bumrah)");
        assertEquals("Jasprit Bumrah", bowlers.get(0).getName());
    }

    @Test
    public void testFindByRole_NoMatches() {
        List<Team> allRounders = teamDao.findByRole("All-Rounder");
        
        assertNotNull(allRounders);
        assertTrue(allRounders.isEmpty(), "Should return an empty list if no players match the role");
    }
}