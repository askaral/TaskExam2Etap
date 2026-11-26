package LMS.Services.Impl;

import LMS.Exception.Exception;
import LMS.Models.Admin;
import LMS.Services.AdminService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class AdminServiceImpl implements AdminService {
    Scanner scanner = new Scanner(System.in);
     Admin admin;

    public AdminServiceImpl(Admin admin) {
        this.scanner = new Scanner(System.in);
        this.admin = admin;
    }

    @Override
    public boolean login() {
        int counter = 3;
        while (counter > 0) {
            try {
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                if(!email.matches(".+@.+\\..+")){
                    throw new IllegalArgumentException("The email address is incomplete! Example: example@gmail.com");
                }
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                if (!admin.getEmail().equals(email) || !admin.getPassword().equals(password)) {
                    throw new Exception("Email or password is incorrect!");
                }

                if (admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
                    System.out.println("******* Welcome Admin *******");
                    return true;
                }

            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }catch (Exception e) {
                System.out.println(e.getMessage());
                counter--;
                System.out.println("Attempts " + counter + " remaining!");
            }
        }
        System.out.println("3 attempts used up, returning to the main menu");
        return false;
    }

    @Override
    public void time() {
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        int hour = time.getHour();
        if(hour >= 5 && hour < 11){
            System.out.println("--- Good morning  Time -> " + time.format(formatter) + " ---");
        }
        else if(hour >= 11 && hour < 17 ){
            System.out.println("--- Good day  Time -> " + time.format(formatter) + " ---");
        }
        else if (hour >= 17 && hour < 22){
            System.out.println("--- Good evening  Time -> " + time.format(formatter) + " ---");
        }
        else {
            System.out.println("--- Good night  Time " + time.format(formatter) + " ---");
        }


    }

    @Override
    public void commands() {
        System.out.print("""
                ------- Admin -------
                Login           -> 1
                Change password -> 2
                Exit            -> 0
                =====================
                """);
        System.out.print("command: ");

    }

    @Override
    public void changePassword() {
        try {
            System.out.print("Current password: ");
            String current = scanner.nextLine();
            if(!current.equals(admin.getPassword())){
                throw new Exception("Incorrect password");
            }
            System.out.print("New password:");
            String newPass = scanner.nextLine();
            if(newPass.length() < 8){
                throw new Exception("Password must be at least 8 characters long!");
            }
            System.out.print("Repeat new password: ");
            String repeatPass = scanner.nextLine();
            if(!newPass.equals(repeatPass)){
                throw new Exception("Incorrect repeat password!");
            }
            admin.setPassword(newPass);
            System.out.println("Password successfully");
        }catch (Exception e){
            System.out.println(e.getMessage());
            System.out.println("Please try again");
        }
    }

    @Override
    public void adminMenu() {
        System.out.println("********** Admin menu **********");
        System.out.println("""
               ------------ Group ------------
               Add group                  -> 1 
               Get group by name          -> 2
               Update group name          -> 3
               Get all groups             -> 4
               Delete group by name       -> 5
               ----------- Student -----------
               Add student to group       -> 6
               Update student             -> 7
               Find student by name       -> 8
               Get student by group name  -> 9
               Get student by lesson name -> 10
               Delete student by email    -> 11
               ----------- Lesson ------------
               Add lesson to group        -> 12
               Get lesson by name         -> 13
               Get lesson by group name   -> 14
               Delete lesson by id        -> 15
               -------------------------------
               Log out                    -> 0""");
        System.out.println("*******************************");
        System.out.print("command: ");
    }

}
