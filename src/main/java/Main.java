import java.util.*;

public class Main {

    public static class Student {
        private String name;
        private String group;
        private int course;
        private List<Integer> grades;

        public Student(String name, String group, int course, List<Integer> grades) {
            this.name = name;
            this.group = group;
            this.course = course;
            this.grades = new ArrayList<>(grades);
        }

        public String getName() {
            return name;
        }

        public String getGroup() {
            return group;
        }

        public int getCourse() {
            return course;
        }

        public void setCourse(int course) {
            this.course = course;
        }

        public List<Integer> getGrades() {
            return grades;
        }

        public double getAverageGrade() {
            if (grades == null || grades.isEmpty()) {
                return 0.0;
            }
            double sum = 0;
            for (int grade : grades) {
                sum += grade;
            }
            return sum / grades.size();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Student student = (Student) o;
            return Objects.equals(name, student.name) &&
                    Objects.equals(group, student.group) &&
                    Objects.equals(grades, student.grades);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, group, grades);
        }

        @Override
        public String toString() {
            return String.format("%s (группа: %s, курс: %d, ср. балл: %.2f)",
                    name, group, course, getAverageGrade());
        }
    }

    public static void removeUnderperformingStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3.0);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3.0) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        boolean found = false;
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println("- " + student.getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("- На данном курсе студентов нет.");
        }
    }

    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван Иванов", "1", 1, List.of(4, 5, 4, 3)));
        students.add(new Student("Пётр Петров", "1", 1, List.of(2, 3, 2, 2)));
        students.add(new Student("Анна Смирнова", "2", 2, List.of(5, 5, 4, 5)));
        students.add(new Student("Елена Кузнецова", "2", 2, List.of(3, 3, 3, 3)));
        students.add(new Student("Дмитрий Соколов", "3", 3, List.of(2, 2, 3, 2)));

        System.out.println("=== Исходный список студентов ===");
        students.forEach(System.out::println);

        System.out.println("\n=== Проверка печати до перевода ===");
        printStudents(students, 1);

        removeUnderperformingStudents(students);
        promoteStudents(students);

        System.out.println("\n=== Список после отчисления и перевода на следующий курс ===");
        students.forEach(System.out::println);

        System.out.println("\n=== Проверка печати после перевода ===");
        printStudents(students, 2);
        printStudents(students, 3);
    }
}
