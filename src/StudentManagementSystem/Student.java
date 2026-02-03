package StudentManagementSystem;

public class Student {
    private final int studentId; // Yêu cầu SRS: Mã SV không được thay đổi (final)
    private String studentName;
    private int age;
    private boolean isMale;
    private double mathScore, physicScore, chemistryScore;
    private double avg;
    private String rank;

    public Student(int id, String name, int age, boolean gender, double math, double physic, double chemistry) {
        this.studentId = id;
        this.studentName = name;
        this.age = age;
        this.isMale = gender;
        this.mathScore = math;
        this.physicScore = physic;
        this.chemistryScore = chemistry;
        updateRank(); // [FR6] Tính điểm TB và xếp loại ngay khi khởi tạo
    }

    public void updateRank() {
        this.avg = (mathScore + physicScore + chemistryScore) / 3;
        // Logic xếp loại theo yêu cầu 6.6
        if (avg >= 8 && mathScore > 6.5 && physicScore > 6.5 && chemistryScore > 6.5) rank = "Giỏi";
        else if (avg >= 6.5 && mathScore > 5 && physicScore > 5 && chemistryScore > 5) rank = "Khá";
        else if (avg >= 5 && mathScore > 3.5 && physicScore > 3.5 && chemistryScore > 3.5) rank = "Trung bình";
        else rank = "Yếu";
    }

    // Getters & Setters
    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String name) { this.studentName = name; }
    public double getAvg() { return avg; }
    public String getRank() { return rank; }

    public void setInfo(String name, int age, double m, double p, double c) {
        this.studentName = name; this.age = age;
        this.mathScore = m; this.physicScore = p; this.chemistryScore = c;
        updateRank();
    }

    public String toString() {
        return String.format("| %-10d | %-20s | %-5d | %-10s | %-7.2f | %-10s |",
                studentId, studentName, age, (isMale ? "Nam" : "Nữ"), avg, rank);
    }
}