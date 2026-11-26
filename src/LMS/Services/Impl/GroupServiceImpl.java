package LMS.Services.Impl;

import LMS.Database.Database;
import LMS.Exception.InvalidGroupNameException;
import LMS.Exception.NotFoundException;
import LMS.Models.Group;
import LMS.Models.Lesson;
import LMS.Models.Student;
import LMS.Services.GroupService;

import java.util.Arrays;
import java.util.Scanner;

public class GroupServiceImpl implements GroupService {
    Scanner scanner = new Scanner(System.in);
    Database database;
    Student student;

    public GroupServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public void add(Group newGroup) {
        while (true) {
            try {
                System.out.print("Enter group name: ");
                String name = scanner.nextLine();
                for (Group group : database.db) {
                    if(group.getGroupName().equals(name)){
                        throw new InvalidGroupNameException("Group name already exists!");
                    }

                }
                if (name.isBlank()) {
                    throw new InvalidGroupNameException("Group name is empty!");
                }
                newGroup.setGroupName(name);
                break;
            } catch (InvalidGroupNameException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.print("Enter description: ");
        newGroup.setDescription(scanner.nextLine());
        Group [] newArray = new Group[database.db.length + 1];
        for (int i = 0; i < database.db.length; i++) {
            newArray[i] = database.db[i];
        }
        newArray[newArray.length - 1] = newGroup;
        database.db = newArray;
        System.out.println("Group successfully added.  ID: " + newGroup.getId());
    }

    @Override
    public String getGroupByName() {
        System.out.print("Enter group name: ");
        String name = scanner.nextLine();
        for (Group g : database.db) {
            if(g != null && g.getGroupName().equals(name)){
                return g.getGroupFullInfo();
            }
        }
        return "Group not found!";
    }

    @Override
    public void updateName() {
        try {
            System.out.print("Current group name: ");
            String oldName = scanner.nextLine();
            Group groupFound = null;
            for (Group g : database.db) {
                if (g != null && g.getGroupName().equals(oldName)) {
                    groupFound = g;
                    break;
                }
            }
            if (groupFound == null){
                throw new NotFoundException("Group with name " + oldName + " not found!");
            }
                System.out.print("Enter new group name: ");
                String newName = scanner.nextLine();
                groupFound.setGroupName(newName);
                System.out.println("Group name successfully updated " + oldName + " to " + newName);
        }catch (NotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Group[] getAllGroups() {
        return database.db;
    }

    @Override
    public void deleteByGroupName() {
        try {
            System.out.print("Enter group name: ");
            String name = scanner.nextLine();
            Group foundGroup = null;
            for (Group g : database.db) {
                if (g != null && g.getGroupName().equalsIgnoreCase(name)) {
                    foundGroup = g;
                    break;
                }
            }

            if (foundGroup == null) {
                throw new NotFoundException("Group not found!");
            }

            Student[] newStudents = new Student[database.students.length];
            int count = 0;

            for (Student s : database.students) {
                if (s != null && s.getGroup() != foundGroup) {
                    newStudents[count++] = s;
                }
            }

            database.students = Arrays.copyOf(newStudents, count);
            Lesson[] newLessons = new Lesson[database.lessons.length];
            count = 0;

            for (Lesson l : database.lessons) {
                if (l != null && l.getGroup() != foundGroup) {
                    newLessons[count++] = l;
                }
            }

            database.lessons = Arrays.copyOf(newLessons, count);

            Group[] newGroups = new Group[database.db.length];
            count = 0;

            for (Group g : database.db) {
                if (g != null && g != foundGroup) {
                    newGroups[count++] = g;
                }
            }

            database.db = Arrays.copyOf(newGroups, count);

            System.out.println("Group " + foundGroup.getGroupName() + ", students and lessons successfully deleted!");

        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

}

