package LMS.Models;

public class Lesson {
    private static int idCounter = 1;
    private String lessonName;
    private String taskDescription;
    private int id;
    private Group group;

    public Lesson() {
        this(null, null, 0);
    }

    public Lesson(String lessonName, String taskDescription, int id) {
        this.lessonName = lessonName;
        this.taskDescription = taskDescription;
        this.id = idCounter++;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public String getLessonName() {
        return lessonName;
    }

    public void setLessonName(String lessonName) {
        this.lessonName = lessonName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return String.format("Id: %d | Lesson: %s  | Task: %s | Group: %s",
                id, lessonName, taskDescription, group);

    }
}
