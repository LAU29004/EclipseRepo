package com.ipl.jdbc;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class TestTeamService {

    public static void main(String[] args) {
        TeamDao dao = new TeamDaoJdbcImpl();
        TeamService service = new TeamServiceImpl(dao);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- IPL TEAM MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Player to Team");
            System.out.println("2. Search Player by Name");
            System.out.println("3. Search Team by Team Name");
            System.out.println("4. List All Player Entries");
            System.out.println("5. Remove a Team Entry");
            System.out.println("6. Find Players by Role");
            System.out.println("7. List Entries Ordered by Player Name");
            System.out.println("8. List Entries Ordered by Team Name");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Player Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Player Role (e.g., Batsman, Bowler): ");
                    String role = scanner.nextLine();
                    System.out.print("Enter Bid Price: ");
                    double bid = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline left over
                    System.out.print("Enter Team Name: ");
                    String teamName = scanner.nextLine();

                    boolean added = service.addPlayer(new Team(name, role, bid, teamName));
                    if (added) {
                        System.out.println("Player added to team successfully.");
                    } else {
                        System.out.println("Failed to add player (Insufficient team management budget constraint).");
                    }
                    break;

                case 2:
                    System.out.print("Enter Player Name to search: ");
                    String searchName = scanner.nextLine();
                    Optional<Team> playerResult = service.search(searchName);
                    if (playerResult.isPresent()) {
                        System.out.println("Found: " + playerResult.get());
                    } else {
                        System.out.println("Player not found with name: " + searchName);
                    }
                    break;

                case 3:
                    System.out.print("Enter Team Name to search: ");
                    String searchTName = scanner.nextLine();
                    Optional<Team> teamResult = service.searchTeam(searchTName);
                    if (teamResult.isPresent()) {
                        System.out.println("Found Entry: " + teamResult.get());
                    } else {
                        System.out.println("No entries found under team name: " + searchTName);
                    }
                    break;

                case 4:
                    List<Team> allEntries = service.listTeam();
                    if (allEntries == null || allEntries.isEmpty()) {
                        System.out.println("No player/team allocations available.");
                    } else {
                        allEntries.forEach(System.out::println);
                    }
                    break;

                case 5:
                    System.out.print("Enter Team Name to remove: ");
                    String deleteTName = scanner.nextLine();
                    try {
                        service.removeTeam(deleteTName);
                        System.out.println("Team entries removed successfully.");
                    } catch (TeamNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.print("Enter Role to filter by: ");
                    String filterRole = scanner.nextLine();
                    List<Team> roleFiltered = service.findByRole(filterRole);
                    if (roleFiltered == null || roleFiltered.isEmpty()) {
                        System.out.println("No players found with the role: " + filterRole);
                    } else {
                        roleFiltered.forEach(System.out::println);
                    }
                    break;

                case 7:
                    List<Team> orderedByName = service.listOrderByName();
                    if (orderedByName == null || orderedByName.isEmpty()) {
                        System.out.println("No entries available.");
                    } else {
                        orderedByName.forEach(System.out::println);
                    }
                    break;

                case 8:
                    List<Team> orderedByTeam = service.listOrderByTeamName();
                    if (orderedByTeam == null || orderedByTeam.isEmpty()) {
                        System.out.println("No entries available.");
                    } else {
                        orderedByTeam.forEach(System.out::println);
                    }
                    break;

                case 9:
                    System.out.println("Exiting system.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}