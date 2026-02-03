package StudentManagementSystem;

public class Student {
    private String id;
    private String fullName;
    private int age;
    private String gender;
    private double mathScore, physicsScore, chemistryScore;
    private double averageScore;
    private String rank;

    public Student(String id, String fullName, int age, String gender, double math, double physics, double chemistry) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.mathScore = math;
        this.physicsScore = physics;
        this.chemistryScore = chemistry;
        calculateResult();
    }

    // Logic tính điểm và xếp loại theo yêu cầu 6.6
    public void calculateResult() {
        this.averageScore = (mathScore + physicsScore + chemistryScore) / 3;
        if (averageScore >= 8.0 && mathScore >= 6.5 && physicsScore >= 6.5 && chemistryScore >= 6.5) {
            this.rank = "Giỏi";
        } else if (averageScore >= 6.5 && mathScore >= 5.0 && physicsScore >= 5.0 && chemistryScore >= 5.0) {
            this.rank = "Khá";
        } else if (averageScore >= 5.0 && mathScore >= 3.5 && physicsScore >= 3.5 && chemistryScore >= 3.5) {
            this.rank = "Trung bình";
        } else {
            this.rank = "Yếu";
        }
    }

    // Getter và Setter
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getAverageScore() { return averageScore; }
    public String getRank() { return rank; }
    public void setScores(double m, double p, double c) {
        this.mathScore = m; this.physicsScore = p; this.chemistryScore = c;
        calculateResult();
    }

    @Override
    public String toString() {
        return String.format("| %-7s | %-18s | %-4d | %-6s | %-7.2f | %-10s |",
                id, fullName, age, gender, averageScore, rank);
    }
}
