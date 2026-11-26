package LMS;

import LMS.Database.Database;
import LMS.Models.Admin;
import LMS.Models.Group;
import LMS.Models.Lesson;
import LMS.Models.Student;
import LMS.Services.GroupService;
import LMS.Services.Impl.AdminServiceImpl;
import LMS.Services.Impl.GroupServiceImpl;
import LMS.Services.Impl.LessonServiceImpl;
import LMS.Services.Impl.StudentServiceImpl;
import LMS.Services.LessonService;
import LMS.Services.StudentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Database database = new Database();
        Admin admin = new Admin("Askar@gmail.com", "Askar1234");
        AdminServiceImpl adminService = new AdminServiceImpl(admin);
        GroupService groupService = new GroupServiceImpl(database);
        StudentService studentService = new StudentServiceImpl(database);
        LessonService lessonService = new LessonServiceImpl(database);
        while (true) {
            adminService.time();
            adminService.commands();
            int command = scanner.nextInt();
            switch (command) {
                case 1 -> {
                    if(adminService.login()) {
                        boolean boo = true;
                        while (boo) {
                            adminService.adminMenu();
                            int adminCommand = scanner.nextInt();
                            switch (adminCommand) {
                                case 1 -> {
                                    groupService.add(new Group());
                                }
                                case 2 ->{
                                    System.out.println(groupService.getGroupByName());
                                }
                                case 3 -> {
                                    groupService.updateName();
                                }
                                case 4 -> {
                                    for (Group allGroup : groupService.getAllGroups()) {
                                        System.out.print(allGroup);
                                    }
                                }
                                case 5 -> {
                                    groupService.deleteByGroupName();
                                }
                                case 6 -> {
                                    studentService.addStudent(new Student());
                                }
                                case 7 -> {
                                    studentService.update();
                                }
                                case 8 -> {
                                    studentService.findStudentByName();
                                }
                                case 9 ->  {
                                    studentService.getStudentByGroupName();
                                }
                                case 11 -> {
                                    studentService.deleteStudentByEmail();
                                }
                                case 12 -> {
                                    lessonService.addLesson(new Lesson());
                                }
                                case 0 -> {
                                    boo = false;
                                }
                            }
                        }
                    }
                }
                case 2 -> {
                    adminService.changePassword();
                }
                case 0 -> {
                    System.out.println("Good bye");
                    return;
                }
            }
        }

    }
}
