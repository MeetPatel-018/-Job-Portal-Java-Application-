package resume;

import java.io.File;
import java.io.FileInputStream;
import java.sql.PreparedStatement;
import java.util.Scanner;
import database.DBConnection;

public class ResumeService {
    private static Scanner sc = new Scanner(System.in);

    public static void createProfile() throws Exception {
        String sql = "insert into forprofile(name,mail_id,mobile_no,resume) values (?,?,?,?)";
        PreparedStatement pst = DBConnection.prepareStatement(sql);
        System.out.println("Enter Your File name");
        String path = sc.nextLine();
        File f = new File(path + ".txt");
        boolean flag = true;
        System.out.println();
        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();
        System.out.println();
        System.out.println("Enter Your Mail ID");
        String id = sc.nextLine();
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
        pst.setString(1, name);
        pst.setString(2, id);
        pst.setString(3, mobile);
        FileInputStream fis = new FileInputStream(f);
        pst.setBinaryStream(4, fis, f.length());
        int res = pst.executeUpdate();
        if (res > 0) {
            System.out.println("Binary File storage success");
        } else {
            System.out.println("Binary File Storage Failed");
        }
    }
}
