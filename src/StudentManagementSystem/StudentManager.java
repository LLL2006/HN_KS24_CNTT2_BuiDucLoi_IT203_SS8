package StudentManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    public static ArrayList<Student> students = new ArrayList<>();

    private static final String NOT_FOUND = "Không tìm thấy sinh viên!";
    private static final String EMPTY_LIST = "Danh sách trống!";

    // [FR1] Thêm sinh viên & Validation (Gộp từ Validator.java)
    public static void insertStudent(Scanner sc) {
        int id;
        while (true) {
            System.out.print("Nhập mã SV (1-9999): ");
            id = Integer.parseInt(sc.nextLine());
            if (findById(id) == null) break;
            System.out.println("Lỗi: Mã ID đã tồn tại!");
        }
        System.out.print("Tên SV: "); String name = sc.nextLine();
        System.out.print("Tuổi (18-30): "); int age = Integer.parseInt(sc.nextLine());
        System.out.print("Giới tính (1:Nam / 0:Nữ): "); boolean gender = sc.nextLine().equals("1");
        System.out.print("Điểm Toán - Lý - Hóa: ");
        double m = sc.nextDouble(), p = sc.nextDouble(), c = sc.nextDouble(); sc.nextLine();

        students.add(new Student(id, name, age, gender, m, p, c));
        System.out.println("Thêm thành công!");
    }

    public static Student findById(int id) {
        for (Student s : students) if (s.getStudentId() == id) return s;
        return null;
    }

    // [FR2] Hiển thị danh sách
    public static void displayAll() {
        if (students.isEmpty()) { System.out.println(EMPTY_LIST); return; }
        printLine();
        System.out.printf("| %-10s | %-20s | %-5s | %-10s | %-7s | %-10s |\n", "Mã SV", "Họ tên", "Tuổi", "G.Tính", "ĐTB", "Xếp loại");
        printLine();
        for (Student s : students) System.out.println(s);
        printLine();
    }

    // [FR5] Xóa sinh viên
    public static void deleteStudent(Scanner sc) {
        System.out.print("Nhập mã SV cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());

        Student s = findById(id);
        if (s != null) {
            System.out.print("Xác nhận xóa (1: Có / 0: Không): ");
            if (sc.nextLine().equals("1")) {
                students.remove(s);
                System.out.println("Đã xóa.");
            }
        } else System.out.println(NOT_FOUND);
    }

    // [FR7] Sắp xếp (Bubble Sort theo ĐTB & Selection Sort theo Tên)
    public static void sortStudents(int type) {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                boolean condition = (type == 1)
                        ? (students.get(j).getAvg() < students.get(j+1).getAvg()) // Giảm dần
                        : (students.get(j).getStudentName().compareToIgnoreCase(students.get(j+1).getStudentName()) > 0);
                if (condition) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j+1));
                    students.set(j+1, temp);
                }
            }
        }
        System.out.println("Đã sắp xếp.");
    }

    // [FR8] Thống kê
    public static void statistical() {
        if (students.isEmpty()) return;
        int g=0, k=0, tb=0, y=0;
        Student max = students.get(0);
        for (Student s : students) {
            if (s.getRank().equals("Giỏi")) g++; else if (s.getRank().equals("Khá")) k++;
            else if (s.getRank().equals("Trung bình")) tb++; else y++;
            if (s.getAvg() > max.getAvg()) max = s;
        }
        System.out.printf("Thống kê: Giỏi:%d, Khá:%d, TB:%d, Yếu:%d\n", g, k, tb, y);
        System.out.println("SV điểm cao nhất: " + max.getStudentName() + " (" + max.getAvg() + ")");
    }

    private static void printLine() { System.out.println("+------------+----------------------+-------+------------+---------+------------+"); }
}