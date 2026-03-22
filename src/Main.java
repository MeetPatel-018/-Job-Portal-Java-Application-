import java.util.Scanner;
import database.DBConnection;
import recruiter.RecruiterService;
import jobseeker.JobSeekerService;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        // Test database connection
        DBConnection.testConnection();
        int a = 1;
        int b = 2;
        
        int choice = 0;
        while (choice != 3) {
            System.out.println("\n=== Job Portal System ===");
            System.out.println("Are you:");
            System.out.println("1. Recruiter");
            System.out.println("2. Job Seeker");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            try {
                choice = sc.nextInt();
                sc.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        RecruiterService.recruiterMenu();
                        break;
                    case 2:
                        JobSeekerService.jobSeekerMenu();
                        break;
                    case 3:
                        System.out.println("Thank you for using Job Portal System!");
                        DBConnection.closeConnection();
                        break;
                    default:
                        System.out.println("Invalid input. Please enter a valid choice (1-3).");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine(); // Clear invalid input
            }
        }
    }
}
