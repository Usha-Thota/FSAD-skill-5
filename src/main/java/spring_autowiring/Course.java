package spring_autowiring;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private int id = 301;
    private String course = "Spring Core";
    private String date = "25-Jan-2026";

    public String toString() {
        return "Course: " + course + " (" + date + ")";
    }
}