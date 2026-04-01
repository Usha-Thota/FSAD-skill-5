package spring_autowiring;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    private final Student student;

    public AppRunner(Student student) {
        this.student = student;
    }

    @Override
    public void run(String... args) {
        student.display();
    }
}