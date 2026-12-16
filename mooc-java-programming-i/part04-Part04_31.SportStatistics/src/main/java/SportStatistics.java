
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String[]> list = new ArrayList<>();

        System.out.println("File:");
        String file = scan.nextLine();

        try ( Scanner scanner = new Scanner(Paths.get(file))) {

            while (scanner.hasNextLine()) {
                String row = scanner.nextLine();

                String[] pieces = row.split(",");
                String firstTeam = pieces[0];
                String secondTeam = pieces[1];
                String firstTeamGames = pieces[2];
                String secondTeamGames = pieces[3];

                list.add(pieces);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Team:");
        String team = scan.nextLine();

        int games = 0;
        int wins = 0;
        int losses = 0;

        for (String[] row : list) {
            String home = row[0];
            String visitor = row[1];
            int homePoints = Integer.valueOf(row[2]);
            int visitorPoints = Integer.valueOf(row[3]);

            if (team.equals(home)) {
                games++;
                if (homePoints > visitorPoints) {
                    wins++;
                } else {
                    losses++;
                }

            } else if (team.equals(visitor)) {
                games++;
                if (visitorPoints > homePoints) {
                    wins++;
                } else {
                    losses++;
                }
            }

        }
        System.out.println("Games: " + games);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);

    }

}
