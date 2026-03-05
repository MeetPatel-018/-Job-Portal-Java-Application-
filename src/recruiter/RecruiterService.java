package recruiter;

import java.sql.PreparedStatement;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import database.DBConnection;

public class RecruiterService {
    private static Scanner sc = new Scanner(System.in);

    public static void recruiterMenu() throws Exception {
        int c = 0;
        while (c != 3) {
            System.out.println("1. Create account as Recruiter");
            System.out.println("2. Login as Recruiter");
            System.out.println("3. Exit");
            c = sc.nextInt();
            switch (c) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    if (loginAccount()) {
                        recruiterDashboard();
                    }
                    break;
                case 3:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Enter valid input");
            }
        }
    }

    private static void recruiterDashboard() throws Exception {
        int c2 = 0;
        while (c2 != 7) {
            System.out.println("1. View job application");
            System.out.println("2. Add new Openings");
            System.out.println("3. Update new Openings");
            System.out.println("4. Delete new Openings");
            System.out.println("5. Resume Details");
            System.out.println("6. Display");
            System.out.println("7. Exit");
            c2 = sc.nextInt();
            sc.nextLine(); // Consume newline
            switch (c2) {
                case 1:
                    System.out.println("Enter the post you want ");
                    String post = sc.nextLine();
                    jobApplication(post);
                    break;
                case 2:
                    addNewOpening();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    printResume();
                    break;
                case 6:
                    display();
                    break;
                case 7:
                    System.out.println("Thank you");
                    break;
            }
        }
    }

    public static void createAccount() throws Exception {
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
        sc.nextLine();
        System.out.println();
        System.out.print("Enter Your mobile Number : ");
        String mobile = "";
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
        String sql1 = "insert into Recruterdata (name,mail_id,mobile_no,pswd) values(?,?,?,?)";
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

    public static boolean loginAccount() throws Exception {
        int c = 0;
        while (c != 1) {
            String sql = "select pswd  from recruterdata where name = ?";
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

    public static void printResume() throws Exception {
        String sql = "select * from forprofile where name = ?";
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        System.out.println("Enter the name : ");
        String s = sc.nextLine();
        pst.setString(1, s);
        java.sql.ResultSet rs = pst.executeQuery();
        boolean x = true;
        while (rs.next()) {
            x = false;
            System.out.println("Enter the FileName");
            String nam = sc.nextLine();
            System.out.println();
            java.sql.Blob b = rs.getBlob(4);
            byte arr[] = b.getBytes(1, (int) b.length());
            String fname = nam + ".txt";  
            java.io.FileOutputStream fos = new java.io.FileOutputStream(fname);
            fos.write(arr);
            fos.close();
            System.out.println("successful");

            System.out.println("Name : " + rs.getString("name"));
            System.out.println("Mail Id : " + rs.getString("mail_id"));
            System.out.println("mobile no : " + rs.getString("mobile_no"));
            System.out.println("Resume : " + rs.getBlob("resume"));
        }
        if (x) {
            System.out.println("Resume Doesn't exist");
        }
    }

    public static void jobApplication(String name) throws Exception {
        String sql = "select * from recruter where post = ?";
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        pst.setString(1, name);
        java.sql.ResultSet rs = pst.executeQuery();
        boolean x = true;
        while (rs.next()) {
            x = false;
            System.out.println("--------------------------------------------------------------");
            System.out.println("|  Company  " + rs.getString("c_name") + "                 |");
            System.out.println("|  Position " + rs.getString("post") + "                 |");
            System.out.println("|  Location " + rs.getString("location") + "                 |");
            System.out.println("|  Salary   " + rs.getDouble("salary") + "                   |");
            System.out.println("-------------------------------------------------------------");
        }
        if (x) {
            System.out.println(" No such application's are there ");
        }
    }

    public static void update() throws Exception {
        String sql = "update recruter set post = ? , salary = ? , location  = ? where c_name = ?";
        System.out.println("Enter the Company name to Change");
        String name = sc.nextLine();
        System.out.println("Enter the New Position");
        String position = sc.nextLine();
        System.out.println("Enter the new Salary");
        double salary = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter the new Location");
        String location = sc.nextLine();
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        pst.setString(1, position);
        pst.setDouble(2, salary);
        pst.setString(3, location);
        pst.setString(4, name);
        int r = pst.executeUpdate();
        if (r > 0) {
            System.out.println("Successful");
        } else {
            System.out.println("Unsuccessful");
        }
    }

    public static void delete() throws Exception {
        System.out.println("Enter Company name which you have to delete");
        String cname = sc.nextLine();
        String sql = "delete from recruter where c_name =  ?";
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        pst.setString(1, cname);
        int r = pst.executeUpdate();
        if (r > 0) {
            System.out.println("Successful");
        } else {
            System.out.println("Unsuccessful");
        }
    }

    public static void display() throws Exception {
        String sql = "select * from recruter";
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        java.sql.ResultSet rs = pst.executeQuery();
        
        System.out.println("+----------------+-----------------+---------------+----------------------+-------------------------+");
        System.out.println("| Company Name   | Position        | Location      | Salary               |");
        System.out.println("+----------------+-----------------+---------------+----------------------+-------------------------+");

        while (rs.next()) {
            String n1 = rs.getString("c_name");
            String n2 = rs.getString("post");
            String n3 = rs.getString("location");
            Double n4 = rs.getDouble("salary");
            System.out.printf("| %-14s | %-15s | %-13s | %-20.2f |\n", n1, n2, n3, n4);
        }

        System.out.println("+----------------+-----------------+---------------+----------------------+-------------------------+");
    }

    public static void addNewOpening() throws Exception {
        System.out.println("Enter the ID");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Company name");
        String name = sc.nextLine();
        System.out.println("Enter the position");
        String position = sc.nextLine();
        System.out.println("Enter the location");
        String location = sc.nextLine();
        System.out.println("Enter the salary");
        double salary = sc.nextDouble();
        
        String sql = "insert into recruter(c_name,post,salary,location) values(?,?,?,?)";
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        pst.setString(1, name);
        pst.setString(2, position);
        pst.setDouble(3, salary);
        pst.setString(4, location);
        int r1 = pst.executeUpdate();
        if (r1 > 0) {
            System.out.println("successful");
        } else {
            System.out.println("unsuccessful");
        }
    }
}
