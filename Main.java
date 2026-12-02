import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String[] teams = new String[4];

        System.out.println("=== Tournament Bracket ===");
        for (int i = 0; i < teams.length; i++) {
            System.out.print("Masukkan nama tim ke-" + (i + 1) + ": ");
            teams[i] = scanner.nextLine();
        }

        System.out.println("\n--- Semifinal ---");
        String finalist1 = chooseWinner(teams[0], teams[1]);
        String finalist2 = chooseWinner(teams[2], teams[3]);

        System.out.println("\n--- Final ---");
        String champion = chooseWinner(finalist1, finalist2);

        System.out.println("\nJuara tournament: " + champion);
    }

    private static String chooseWinner(String team1, String team2) {
        System.out.println("\nPertandingan: " + team1 + " vs " + team2);

        while (true) {
            System.out.print("Pilih pemenang (1 = " + team1 + ", 2 = " + team2 + "): ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                return team1;
            }
            if (choice.equals("2")) {
                return team2;
            }

            System.out.println("Input tidak valid. Masukkan 1 atau 2.");
        }
    }
}
