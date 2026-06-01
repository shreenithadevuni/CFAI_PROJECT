import java.util.*;

class JobSeeker {
    int seekerId;
    String seekerName;
    String[] skills;

    JobSeeker(int seekerId, String seekerName, String[] skills) {
        this.seekerId = seekerId;
        this.seekerName = seekerName;
        this.skills = skills;
    }
}

public class JobNetworkSystem {

    public static void main(String[] args) {

        JobSeeker[] seekers = {
                new JobSeeker(101, "Rahul Sharma",
                        new String[]{"Java", "SQL"}),

                new JobSeeker(102, "Priya Reddy",
                        new String[]{"Python", "Data Analysis"}),

                new JobSeeker(103, "Arjun Kumar",
                        new String[]{"HTML", "CSS", "JavaScript"}),

                new JobSeeker(104, "Sneha Patel",
                        new String[]{"UI/UX Design"}),

                new JobSeeker(105, "Neha Singh",
                        new String[]{"Python", "Machine Learning"}),

                new JobSeeker(106, "Kiran Rao",
                        new String[]{"Java", "Spring Boot"}),

                new JobSeeker(107, "Akash Verma",
                        new String[]{"Java", "React"})
        };

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" JOBMATCH GRAPH RECRUITMENT SYSTEM");
        System.out.println("=================================");

        System.out.print("\nEnter Candidate ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (JobSeeker js : seekers) {

            if (js.seekerId == id) {

                found = true;

                System.out.println("\nCandidate ID: " + js.seekerId);
                System.out.println("Candidate Name: " + js.seekerName);

                System.out.print("Skills: ");

                for (int i = 0; i < js.skills.length; i++) {
                    System.out.print(js.skills[i]);

                    if (i < js.skills.length - 1) {
                        System.out.print(", ");
                    }
                }

                System.out.println("\n\nMatching Jobs:");

                List<String> skillList = Arrays.asList(js.skills);

                if (skillList.contains("Java")) {
                    System.out.println("Java Developer");
                }

                if (skillList.contains("Java") &&
                        skillList.contains("SQL")) {
                    System.out.println("Software Engineer");
                }

                if (skillList.contains("Python") &&
                        skillList.contains("Data Analysis")) {
                    System.out.println("Data Analyst");
                }

                if (skillList.contains("Python") &&
                        skillList.contains("Machine Learning")) {
                    System.out.println("Data Scientist");
                }

                if (skillList.contains("HTML") &&
                        skillList.contains("CSS") &&
                        skillList.contains("JavaScript")) {
                    System.out.println("Frontend Developer");
                }

                if (skillList.contains("UI/UX Design")) {
                    System.out.println("UI/UX Designer");
                }

                if (skillList.contains("Java") &&
                        skillList.contains("React")) {
                    System.out.println("Full Stack Developer");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Candidate Not Found");
        }

        sc.close();
    }
}