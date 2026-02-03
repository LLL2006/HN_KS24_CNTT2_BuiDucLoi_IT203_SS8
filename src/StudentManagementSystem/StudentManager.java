package StudentManagementSystem;

public class StudentManager {
    private Student[] students = new Student[100];
    private int count = 0;

    public boolean addStudent(Student s) {
        if (count >= students.length) return false;
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(s.getId())) return false;
        }
        students[count++] = s;
        return true;
    }

    public void displayAll() {
        if (count == 0) { System.out.println("Danh sách trống!"); return; }
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("| Mã SV   | Họ và Tên          | Tuổi | G.Tính | Điểm TB | Xếp loại   |");
        System.out.println("-------------------------------------------------------------------------");
        for (int i = 0; i < count; i++) System.out.println(students[i]);
        System.out.println("-------------------------------------------------------------------------");
    }

    public Student findById(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) return students[i];
        }
        return null;
    }

    public boolean deleteStudent(String id) {
        int index = -1;
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) { index = i; break; }
        }
        if (index != -1) {
            for (int i = index; i < count - 1; i++) students[i] = students[i + 1];
            students[--count] = null;
            return true;
        }
        return false;
    }

    // Sắp xếp Bubble Sort theo điểm TB giảm dần [FR7]
    public void sortByScore() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].getAverageScore() < students[j+1].getAverageScore()) {
                    Student temp = students[j];
                    students[j] = students[j+1];
                    students[j+1] = temp;
                }
            }
        }
    }

    public void showStatistics() {
        int g = 0, k = 0, tb = 0, y = 0;
        Student max = students[0];
        for (int i = 0; i < count; i++) {
            String r = students[i].getRank();
            if (r.equals("Giỏi")) g++; else if (r.equals("Khá")) k++;
            else if (r.equals("Trung bình")) tb++; else y++;
            if (students[i].getAverageScore() > max.getAverageScore()) max = students[i];
        }
        System.out.println("Thống kê: Giỏi:" + g + ", Khá:" + k + ", TB:" + tb + ", Yếu:" + y);
        System.out.println("SV điểm cao nhất: " + max.getFullName() + " (" + max.getAverageScore() + ")");
    }
}
