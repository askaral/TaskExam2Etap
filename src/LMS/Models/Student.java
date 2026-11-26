package LMS.Models;

import LMS.Enums.Gender;

public class Student {
    private static int idCount = 1;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    int id;
    private Gender gender;
    private Group group;

    public Student() {
        this(null, null, null, null, 0, null, null);
    }

    public Student(String firstName, String lastName, String email, String password, int id, Gender gender, Group group) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.id = idCount++;
        this.gender = gender;
        this.group = group;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public String getFirstName() {

        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {

        return lastName;
    }

    public void setLastName(String lastName) {

        this.lastName = lastName;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getPassword(){
    return password;
    }

    public void setPassword(String password) {

        this.password = password;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public Gender getGender() {

        return gender;
    }

    public void setGender(Gender gender) {

        this.gender = gender;
    }

    @Override
    public String toString() {
        return String.format("Id: %d | %s %s | Email: %s | Password: ******** | Gender: %s",
                id, firstName, lastName, email, gender);

    }
}

