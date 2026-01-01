import java.util.Scanner;

public class SkillDecayTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("SKILL DECAY TRACKER");
        System.out.println("------------------");

        System.out.print("Enter number of skills: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nSkill " + i);
            System.out.print("Days since last practice: ");
            int days = sc.nextInt();

            System.out.print("Total practice hours so far: ");
            int hours = sc.nextInt();

            String status;

            if (days > 30 && hours < 20) {
                status = "High Decay";
            } else if (days > 15) {
                status = "Moderate Decay";
            } else {
                status = "Low Decay";
            }

            System.out.println("Skill Status: " + status);

            if (status.equals("High Decay")) {
                System.out.println("Advice: Restart practice immediately");
            } else if (status.equals("Moderate Decay")) {
                System.out.println("Advice: Revise regularly");
            } else {
                System.out.println("Advice: Maintain consistency");
            }
        }

        sc.close();
    }
}