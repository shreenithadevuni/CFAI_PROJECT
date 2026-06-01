import java.util.*;

class Candidate {
    int id;
    String name;
    int experience;
    String jobTitle;

    Candidate(int id, String name, int experience, String jobTitle) {
        this.id = id;
        this.name = name;
        this.experience = experience;
        this.jobTitle = jobTitle;
    }
}

public class JobMatchBPlus {

    public static void main(String[] args) {

        ArrayList<Candidate> candidates = new ArrayList<>();

        candidates.add(new Candidate(101, "Rahul Sharma", 2, "Software Engineer"));
        candidates.add(new Candidate(102, "Priya Reddy", 5, "Data Analyst"));
        candidates.add(new Candidate(103, "Arjun Kumar", 3, "Web Developer"));
        candidates.add(new Candidate(104, "Sneha Patel", 1, "UI/UX Designer"));
        candidates.add(new Candidate(105, "Neha Singh", 4, "Data Scientist"));
        candidates.add(new Candidate(106, "Kiran Rao", 6, "Java Developer"));
        candidates.add(new Candidate(107, "Akash Verma", 3, "Full Stack Developer"));

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" JOBMATCH RECRUITMENT SYSTEM");
        System.out.println("=================================");

        System.out.print("Enter Minimum Experience: ");
        int minExp = sc.nextInt();

        System.out.print("Enter Maximum Experience: ");
        int maxExp = sc.nextInt();

        boolean found = false;

        System.out.println("\nMatching Candidates:\n");

        for (Candidate c : candidates) {
            if (c.experience >= minExp && c.experience <= maxExp) {
                System.out.println(
                        c.id + " - " +
                        c.name + " - " +
                        c.experience + " Years - " +
                        c.jobTitle);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Candidates Found in the Given Range.");
        }

        sc.close();
    }
}