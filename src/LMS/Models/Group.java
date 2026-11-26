package LMS.Models;

import LMS.Database.Database;

import java.util.Arrays;

public class Group {
    Database database;
    private static int idCounter = 1;
    private int id;
    private String groupName;
    private String description;
    private Student [] students = new Student[0];
    private Lesson [] lessons = new Lesson[0];


    public Group(Database database) {
        this.database = database;
    }

    public  Group() {
        this(null, null);

    }
    public Group(String groupName, String description) {
        this.id = idCounter++;
        this.groupName = groupName;
        this.description = description;
    }

    public Student[] getStudents() {
        return students;
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    public Lesson[] getLessons() {
        return lessons;
    }

    public void setLessons(Lesson[] lessons) {
        this.lessons = lessons;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public void addStudent(Student student) {
        Student[] newStudents = Arrays.copyOf(students, students.length + 1);

        newStudents[newStudents.length - 1] = student;

        students = newStudents;
    }
    public String getGroupFullInfo(){
        StringBuilder result = new StringBuilder();

        result.append(String.format("""
                ID: %d | Group name: %s | Description: %s | students: %d | lessons: %d
                """, this.id, groupName, description, students.length, lessons.length ));
        result.append("Students:\n");

        if (students.length == 0) {
            result.append("No students\n");
        } else {
            for (Student student : students) {
                result.append(student).append("\n");
            }
        }

        result.append("Lessons:\n");

        if (lessons.length == 0) {
            result.append("No lessons");
        } else {
            for (Lesson lesson : lessons) {
                result.append(lesson).append("\n");
            }
        }

        return result.toString();

    }

    @Override
    public String toString() {

         return String.format("""
                ID: %d | Group name: %s | Description: %s | students: %d | lessons: %d
                """, this.id, groupName, description, students.length, lessons.length );
    }
}
