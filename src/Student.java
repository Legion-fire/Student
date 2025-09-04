import java.util.Map;

public class Student {
    private final String name;
    private final Map<String, Integer>  grades;

    public Student(String name, Map<String, Integer> grades) {
        this.name = name;
        this.grades = grades;
    }

    public final Map<String, Integer> getGrades() {
        return grades;
    }
}
