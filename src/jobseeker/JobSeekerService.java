package jobseeker;

import java.sql.PreparedStatement;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import database.DBConnection;
import resume.ResumeService;

public class JobSeekerService {
    private static Scanner sc = new Scanner(System.in);

    public static void jobSeekerMenu() throws Exception {
        int c = 0;
        while (c != 3) {
            System.out.println("1. Create a account");
            System.out.println("2. Login ");
            System.out.println("3. Exit");
            c = sc.nextInt();
            sc.nextLine();
            switch (c) {
                case 1:
                    signup();
                    break;
                case 2:
                    if (login()) {
                        forjob();
                    }
                    break;
                case 3:
                    System.out.println("Thank you");
                    break;
            }
        }
    }

    public static void signup() throws Exception {
        boolean flag = true;
        System.out.println();
        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();
        String email = "";
        System.out.println();
        while (true) {
            System.out.println("Enter Email : ");
            email = sc.next();
            String regex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(email);
            if (matcher.matches()) {
                break;
            } else {
                System.out.println("   Enter Valid Email");
            }
        }
        System.out.println();
        System.out.print("Enter Your mobile Number : ");
        String mobile = "";
        sc.nextLine();
        while (flag) {
            mobile = sc.nextLine();
            if (mobile.charAt(0) != '0' && mobile.length() == 10) {
                for (int i = 0; i < 10; i++) {
                    if (mobile.charAt(i) >= '0' && mobile.charAt(i) <= '9') {
                        flag = false;
                        break;
                    } else {
                        System.out.println();
                        System.out.println("----------------------------------------------------");
                        System.out.println("Please Enter Valid Number Don't Write Alphabets");
                        System.out.print("Re-Enter Your Mobile Number: ");
                        break;
                    }
                }
            } else {
                System.out.println();
                System.out.println("----------------------------------------------------");
                System.out.println();
                System.out.println("Please Enter 10-Digit Number And Number Is ");
                System.out.println("Not Starting With 0");
                System.out.println();
                System.out.print("Re-enter Your Mobile Number : ");
            }
        }
        try {
            verified();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Set Password");
        String psdw = sc.nextLine();
        String sql1 = "insert into data(name,mail_id,mobile_no,pswd) values(?,?,?,?)";
        PreparedStatement pst = DBConnection.prepareStatement(sql1);
        pst.setString(1, name);
        pst.setString(2, email);
        pst.setString(3, mobile);
        pst.setString(4, psdw);
        int r1 = pst.executeUpdate();
        if (r1 > 0) {
            System.out.println("Inserted");
        } else {
            System.out.println("Failed");
        }
    }

    public static boolean login() throws Exception {
        int c = 0;
        while (c != 1) {
            String sql = "select pswd  from data where name = ?";
            System.out.println("Enter Username");
            String name1 = sc.nextLine();
            PreparedStatement pst = DBConnection.prepareStatement(sql);
            pst.setString(1, name1);
            java.sql.ResultSet rs = pst.executeQuery();
            String check = "";
            while (rs.next()) {
                check = rs.getString("pswd");
            }
            System.out.println("Enter your password");
            String pswd1 = sc.nextLine();
            if (check.equals(pswd1)) {
                System.out.println("Successfully Logged in");
                return true;
            } else {
                System.out.println("Wrong Username or password");
            }
            System.out.println("Type 1 for exit");
            c = sc.nextInt();
            sc.nextLine();
        }
        return false;
    }

    public static void verified() throws Exception {
        boolean f = true;
        System.out.println();
        System.out.println("----------------------------------------------------");
        System.out.println();
        System.out.println("Sending OTP To Your Device....");
        while (f) {
            Thread.sleep(2000);
            System.out.println();
            int r = (int) (Math.random() * 10000);
            System.out.println("OTP Received On Your Phone : " + r);
            System.out.println();
            System.out.print("Enter Your OTP : ");
            int r1 = sc.nextInt();
            if (r1 == r) {
                System.out.println();
                System.out.println("-------------------- VERIFIED ----------------------");
                System.out.println();
                f = false;
            } else {
                System.out.println();
                System.out.println("----------------------------------------------------");
                System.out.println();
                System.out.println("Entered OTP Is Wrong!");
                System.out.println();
                System.out.println("Re-sending the OTP...");
            }
        }
    }

    public static void forjob() throws Exception {
        int c2 = 0;
        while (c2 != 3) {
            System.out.println("1. Create your Job profile");
            System.out.println("2. View Jobs");
            System.out.println("3. Exit");
            c2 = sc.nextInt();
            sc.nextLine();
            switch (c2) {
                case 1:
                    ResumeService.createProfile();
                    break;
                case 2:
                    viewJobs();
                    break;
                case 3:
                    System.out.println("Thank you");
                    break;
            }
        }
    }

    public static void viewJobs() throws Exception {
        String c = "";
        while (!c.equalsIgnoreCase("NO")) {
            recruiter.RecruiterService.display();
            System.out.println("Enter the Position that you are looking for");
            String pos = sc.nextLine();
            System.out.println("Enter the Name of the Company");
            String cname = sc.nextLine();
            String sql = "select * from recruter where post = ? AND c_name = ?";
            PreparedStatement pst = DBConnection.prepareStatement(sql);
            try {
                pst.setString(1, pos);
                pst.setString(2, cname);
            } catch (Exception e) {
                System.out.println(e.getStackTrace());
            }
            java.sql.ResultSet rs2 = pst.executeQuery();
            if (rs2.next()) {
                System.out.println();
                System.out.println("Resume has been sent to the Recruiter!!");
                System.out.println();
                recruiter.RecruiterService.jobApplication(pos);
                break;
            } else {
                System.out.println("Position or Company Doesn't Exist");
            }
            System.out.println("Want to continue YES / NO");
            c = sc.nextLine();
        }
    }
}
