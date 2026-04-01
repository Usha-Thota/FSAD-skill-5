package spring_autowiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 10;
    private String name = "Divya";
    private String gender = "Female";

    @Autowired   // 🔥 AUTOWIRING
    private Course course;

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println(course);
    }
}