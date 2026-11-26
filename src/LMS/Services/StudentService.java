package LMS.Services;

import LMS.Models.Student;

public interface StudentService {
    void addStudent(Student student);
    void update();
    void findStudentByName();
    void getStudentByGroupName();
    void deleteStudentByEmail();

}
