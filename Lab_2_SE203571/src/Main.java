
import controller.manager.ClubManager;
import controller.manager.PlayerManager;
import util.ClubsInputter;
import util.Inputter;
import util.PlayersInputter;
import controller.handler.ProgramHandler;
import view.View;
import controller.handler.ClubHandler;
import controller.handler.PlayerHandler;

public class Main {

    public static void main(String[] args) {
        Inputter input = new Inputter();
        ClubsInputter clubInput = new ClubsInputter(input);
        PlayersInputter playerInput = new PlayersInputter(input);
        ClubManager clubManager = new ClubManager();
        PlayerManager playerManager = new PlayerManager();
        View view = new View();
        ProgramHandler main = new ProgramHandler();
        ClubHandler club = new ClubHandler();
        PlayerHandler player = new PlayerHandler();

        int choice;
        do {
            view.showMenu();
            choice = input.getMenuChoice("");
            System.out.println();
            switch (choice) {
                case 1:
                    club.listAllClubs(clubManager, view);
                    break;
                case 2:
                    club.addClub(clubManager, clubInput, input, view);
                    break;
                case 3:
                    club.searchClubById(clubManager, clubInput, view);
                    break;
                case 4:
                    club.updateClub(clubManager, clubInput, input, view);
                    break;
                case 5:
                    club.filterClubsByBudget(clubManager, clubInput, view);
                    break;
                case 6:
                    player.listAllPlayers(playerManager, clubManager, view);
                    break;
                case 7:
                    player.searchPlayersByName(playerManager, input, view);
                    break;
                case 8:
                    player.addPlayer(playerManager, clubManager, playerInput, clubInput, input, view);
                    break;
                case 9:
                    player.removePlayer(playerManager, playerInput, input, view);
                    break;
                case 10:
                    player.updatePlayer(playerManager, playerInput, input, view);
                    break;
                case 11:
                    player.listPlayersByPosition(playerManager, playerInput, view);
                    break;
                case 12:
                    main.saveData(clubManager, playerManager, view);
                    break;
                case 13:
                    main.loadData(clubManager, playerManager, view);
                    break;
                case 14:
                    main.quit(clubManager, playerManager, input, view);
                    break;
                default:
                    view.showError("Invalid option! Please choose 1-14.");
            }
        } while (choice != 14);
    }
}
