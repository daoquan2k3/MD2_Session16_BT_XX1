package ss16;

import java.util.*;
import java.util.stream.Collectors;

public class ss16_xx1 {
    public static Map<String, Student> students = new HashMap<>();
    public static class Student {
        private String name;
        private String major;
        private double score;
        public Student (){}
        public Student(String name, String major, double score) {
            this.name = name;
            this.major = major;
            this.score = score;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMajor() {
            return major;
        }

        public void setMajor(String major) {
            this.major = major;
        }

        public double getScore() {
            return score;
        }

        public void setScore(double score) {
            this.score = score;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", major='" + major + '\'' +
                    ", score=" + score +
                    '}';
        }
    }
    static void statisticStudent() {
        System.out.println("Thống kê sinh viên theo chuyên ngành");
        Map<String, Long> studentByMajor = students.values().stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));
        studentByMajor.forEach((name, count) -> System.out.println(name + ": " + count));
    }

    static void sortStudents (Scanner sc) {
        System.out.println("\n--- Sắp xếp chuyên ngành theo số lượng giảm dần ---");
        Map<String, Long> studentByMajor = students.values().stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));

        studentByMajor.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> System.out.println("Ngành " + entry.getKey() + " có: " + entry.getValue() + " SV"));
    }

    static void displayStudents (Scanner sc) {
        System.out.println("\n--- Danh sách chi tiết sinh viên ---");
        Map<String, List<Student>> grouped = students.values().stream()
                .collect(Collectors.groupingBy(Student::getMajor));

        grouped.forEach((major, list) -> {
            System.out.println("Chuyên ngành: " + major);
            list.forEach(s -> System.out.println("  + " + s));
        });
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        students.put("SV01", new Student("Nguyễn Văn A", "IT", 8.5));
        students.put("SV02", new Student("Trần Thị B", "IT", 7.0));
        students.put("SV03", new Student("Lê Văn C", "Kinh tế", 9.0));
        students.put("SV04", new Student("Phạm Minh D", "IT", 6.5));
        students.put("SV05", new Student("Hoàng Lan E", "Marketing", 8.0));
        students.put("SV06", new Student("Đỗ Nam F", "Kinh tế", 7.5));
        students.put("SV07", new Student("Bùi Bích G", "Marketing", 8.8));
        students.put("SV08", new Student("Vũ Long H", "IT", 9.2));
        students.put("SV09", new Student("Ngô Kiều I", "Ngôn ngữ", 7.2));
        students.put("SV10", new Student("Lý Triều J", "Kinh tế", 8.1));

        displayStudents(sc);
        statisticStudent();
        sortStudents(sc);
    }
}
