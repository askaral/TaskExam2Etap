package LMS.Services.Impl;

import LMS.Database.Database;
import LMS.Enums.Gender;
import LMS.Exception.InvalidEmail;
import LMS.Exception.InvalidGroupNameException;
import LMS.Exception.NotFoundException;
import LMS.Models.Group;
import LMS.Models.Student;
import LMS.Services.StudentService;

import java.util.Arrays;
import java.util.Scanner;

public class StudentServiceImpl implements StudentService {
    Scanner scanner = new Scanner(System.in);
    Group group;
    Database database;

    public StudentServiceImpl(Database database) {
        this.database = database;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    @Override
    public void addStudent(Student student) {
        Group group1 = null;
        String name = "";
        while (true) {
            try {
                System.out.print("Enter group name: ");
                name = scanner.nextLine();
                for (Group g : database.db) {
                    if (g != null && g.getGroupName().equals(name)) {
                        group1 = g;
                        break;
                    }
                }
                if (group1 == null) {
                    throw new InvalidGroupNameException("❌ Group name not found!");
                }
                break;
            } catch (InvalidGroupNameException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.print("Enter first name: ");
        student.setFirstName(scanner.nextLine());
        System.out.print("Enter last name: ");
        student.setLastName(scanner.nextLine());
        while (true) {
            try {
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                boolean exists = false;
                for (Student s : database.students) {
                    if (s != null && s.getEmail().equals(email)) {
                        exists = true;
                        break;
                    }
                }
                if (exists) {
                    throw new InvalidEmail("❌ This email address already exists; please enter a different one!");
                }
                student.setEmail(email);
                break;
            } catch (InvalidEmail e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Enter password: ");
                String password = scanner.nextLine();
                if (password.length() < 8) {
                    throw new Exception("❌ Please enter more than 8 symbols");
                }
                student.setPassword(password);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.print("Enter gender (MALE/FEMALE): ");
        student.setGender(Gender.valueOf(scanner.nextLine().toUpperCase()));
        Student[] newStudent = new Student[database.students.length + 1];
        for (int i = 0; i < database.students.length; i++) {
            newStudent[i] = database.students[i];
        }
        newStudent[newStudent.length - 1] = student;
        database.students = newStudent;
        student.setGroup(group1);
        group1.addStudent(student);
        System.out.println(
                student.getFirstName() + " " + student.getLastName() +
                        " in group " + name + " successfully added.  ID: " + student.getId());
    }

    @Override
    public void update() {


        System.out.print("Enter student email: ");
        String email = scanner.nextLine();

        Student foundStudent = null;

        for (Student s : database.students) {
            if (s != null && s.getEmail().equalsIgnoreCase(email)) {
                foundStudent = s;
                break;
            }
        }

        if (foundStudent == null) {
            System.out.println("Student not found!");
            return;
        }

        //System.out.println("\nStudent found:");
        System.out.println(foundStudent);

        while (true) {
            try {
                System.out.println("""
                                            
                        What do you want to update?
                        0. Exit
                        1. First name
                        2. Last name
                        3. Email
                        4. Password
                        5. Gender
                        """);

                System.out.print("Choose command: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    System.out.println("Update cancelled!");
                    return;
                }

                switch (choice) {

                    case 1:
                        System.out.print("Enter new first name: ");
                        foundStudent.setFirstName(scanner.nextLine());
                        break;

                    case 2:
                        System.out.print("Enter new last name: ");
                        foundStudent.setLastName(scanner.nextLine());
                        break;

                    case 3:
                        while (true) {
                            try {
                                System.out.print("Enter new email: ");
                                String newEmail = scanner.nextLine();

                                if (!isValidEmail(newEmail)) {
                                    throw new InvalidEmail("The email address is incomplete! Example: example@gmail.com");

                                }

                                if (isEmailExists(newEmail, foundStudent)) {
                                    throw new InvalidEmail("This email already exists!");
                                }

                                foundStudent.setEmail(newEmail);
                                break;

                            } catch (InvalidEmail e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        break;

                    case 4:
                        while (true) {
                            System.out.print("Enter new password: ");
                            String password = scanner.nextLine();

                            if (password.length() < 8) {
                                System.out.println("Password must contain at least 8 characters!");
                                continue;
                            }

                            foundStudent.setPassword(password);
                            break;
                        }
                        break;

                    case 5:
                        while (true) {
                            System.out.print("Enter gender (MALE/FEMALE): ");

                            try {
                                Gender gender = Gender.valueOf(
                                        scanner.nextLine().toUpperCase()
                                );

                                foundStudent.setGender(gender);
                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println(
                                        "Invalid gender! Enter MALE or FEMALE."
                                );
                            }
                        }
                        break;

                    default:
                        System.out.println("Invalid command!");
                        continue;
                }

                System.out.println("\nStudent successfully updated!");
                System.out.println(foundStudent);
                break;

            } catch (InvalidEmail e) {
                System.out.println("Please enter a number!");
                scanner.nextLine();
            }

        }
    }


    private boolean isValidEmail(String email) {
        return email.matches(".+@.+\\..+");
    }
    private boolean isEmailExists(String email, Student currentStudent) {
        for (Student s : database.students) {
            if (s != null &&
                    s != currentStudent &&
                    s.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
    @Override
    public void findStudentByName() {
        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            boolean found = false;

            for (Student s : database.students) {
                if (s != null && s.getFirstName().equalsIgnoreCase(name)) {
                    System.out.println(s);
                    found = true;
                }
            }

            if (!found) {
                throw new NotFoundException("Student not found!");
            }

        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void getStudentByGroupName() {
        try {
            System.out.print("Enter group name: ");
            String groupName = scanner.nextLine();

            boolean groupFound = false;
            boolean studentFound = false;

            for (Group g : database.db) {
                if (g != null && g.getGroupName().equalsIgnoreCase(groupName)) {
                    groupFound = true;

                    for (Student s : database.students) {
                        if (s != null && s.getGroup() == g) {
                            System.out.println(s);
                            studentFound = true;
                        }
                    }

                    break;
                }
            }

            if (!groupFound) {
                throw new NotFoundException("Group not found!");
            }

            if (!studentFound) {
                throw new NotFoundException("No students found in this group!");
            }

        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void deleteStudentByEmail() {
        try {
            System.out.print("Enter student email: ");
            String email = scanner.nextLine();
            Student foundStudent = null;
            for (Student s : database.students) {
                if (s != null &&
                        s.getEmail().equalsIgnoreCase(email)) {
                    foundStudent = s;
                    break;
                }
            }

            if (foundStudent == null) {
                throw new NotFoundException("Student not found!");
            }
            Student[] newStudents =
                    new Student[database.students.length];

            int count = 0;

            for (Student s : database.students) {
                if (s != foundStudent) {
                    newStudents[count++] = s;
                }
            }

            database.students = Arrays.copyOf(newStudents, count);
            Group group = foundStudent.getGroup();

            if (group != null) {
                Student[] groupStudents =
                        new Student[group.getStudents().length];

                count = 0;

                for (Student s : group.getStudents()) {
                    if (s != foundStudent) {
                        groupStudents[count++] = s;
                    }
                }

                group.setStudents(Arrays.copyOf(groupStudents, count));
            }

            System.out.println(foundStudent.getFirstName() + " " + foundStudent.getLastName() + " successfully deleted!");

        } catch (NotFoundException e) {
            System.out.println(e.getMessage());

        }
    }
}
