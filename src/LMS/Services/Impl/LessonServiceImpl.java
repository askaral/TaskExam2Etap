package LMS.Services.Impl;

import LMS.Database.Database;
import LMS.Exception.NotFoundException;
import LMS.Models.Group;
import LMS.Models.Lesson;
import LMS.Models.Student;
import LMS.Services.LessonService;

import java.util.Scanner;

public class LessonServiceImpl implements LessonService {
    Scanner scanner = new Scanner(System.in);
    Group group;
    Database database;

    public LessonServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public void addLesson(Lesson lesson) {
        Group foundGroup = null;
        try {
            System.out.print("Enter group name: ");
            String groupName = scanner.nextLine();

            for (Group g : database.db) {
                if (g != null &&
                        g.getGroupName().equalsIgnoreCase(groupName)) {
                    foundGroup = g;
                    break;
                }
            }

            if (foundGroup == null) {
                throw new NotFoundException("Group not found!");
            }

            System.out.print("Enter lesson name: ");
            String lessonName = scanner.nextLine();

            System.out.print("Enter task description: ");
            String taskDescription = scanner.nextLine();
            Lesson [] newLesson = new Lesson[database.lessons.length + 1];
            for (int i = 0; i < database.lessons.length; i++) {
                newLesson[i] = database.lessons[i];
            }
            newLesson[newLesson.length - 1] = lesson;
            database.lessons = newLesson;
            lesson.setGroup(foundGroup);
            System.out.println(
                    lesson.getLessonName()+ " " +
                            " in group " + groupName + " successfully added.  ID: " + lesson.getId());

        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
