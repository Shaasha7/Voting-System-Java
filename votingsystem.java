import java.util.*;

public class VotingSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Candidate> candidates = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=== Voting System Simulation ===");

        candidates.add(new Candidate("Alice"));
        candidates.add(new Candidate("Bob"));
        candidates.add(new Candidate("Charlie"));

        while (true) {
            System.out.println("\n1. Show Candidates");
            System.out.println("2. Vote");
            System.out.println("3. Show Results");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: showCandidates(); break;
                case 2: vote(); break;
                case 3: showResults(); break;
                case 4: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void showCandidates() {
        for (int i = 0; i < candidates.size(); i++) {
            System.out.println((i + 1) + ". " + candidates.get(i).name);
        }
    }

    static void vote() {
        showCandidates();
        System.out.print("Enter candidate number: ");
        int choice = sc.nextInt();

        if (choice > 0 && choice <= candidates.size()) {
            candidates.get(choice - 1).votes++;
            System.out.println("Vote recorded!");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    static void showResults() {
        for (Candidate c : candidates) {
            System.out.println(c.name + " - " + c.votes + " votes");
        }
    }
}

class Candidate {
    String name;
    int votes;

    Candidate(String name) {
        this.name = name;
        this.votes = 0;
    }
}