# Voting-System-Java
A simple Voting System Simulation built using Java, demonstrating core Object-Oriented Programming concepts like classes, objects, and dynamic data handling with ArrayList. The system allows users to view candidates, cast votes, and display results in real time.
🗳️ Voting System Simulation (Java)

A simple and interactive Voting System Simulation built using Java.
This project demonstrates core Object-Oriented Programming (OOP) concepts and basic user interaction through a console-based interface.

📌 Features
🧑‍🤝‍🧑 View list of candidates
🗳️ Cast votes for candidates
📊 Display real-time voting results
⚠️ Input validation for correct voting
🛠️ Tech Stack
Java
OOP Concepts (Classes & Objects)
ArrayList (Dynamic Data Handling)
🚀 How It Works
The system displays a list of candidates
User selects a candidate by entering a number
Vote is recorded and stored
Results can be viewed anytime
💻 Code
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
<img width="1662" height="747" alt="Screenshot 2026-04-15 111743" src="https://github.com/user-attachments/assets/4682d601-a735-4212-b147-01c0a41b924d" />
<img width="1427" height="748" alt="image" src="https://github.com/user-attachments/assets/8e956b21-0fda-4306-af25-f53a661548f3" />

📚 What I Learned
Applying OOP concepts in real-world problems
Managing dynamic data using ArrayList
Handling user input in Java
Building simple console-based applications
🔮 Future Improvements
🔐 One user → one vote system
🏆 Winner detection feature
💾 File/database storage
🎨 GUI using Java Swing
📌 Author

Shalini Udayakumar
Engineering Student | Java | Python | OOP | Frontend
