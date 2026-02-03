package StudentManagementSystem;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN (SRS) =====");
            System.out.println("1. Thêm mới    2. Hiển thị    3. Tìm kiếm");
            System.out.println("4. Cập nhật    5. Xóa SV      7. Sắp xếp");
            System.out.println("8. Thống kê    9. Thoát");
            System.out.print("Chọn chức năng (1-9): ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: StudentManager.insertStudent(sc); break;
                case 2: StudentManager.displayAll(); break;
                case 5: StudentManager.deleteStudent(sc); break;
                case 7:
                    System.out.print("1: Điểm giảm dần / 2: Tên A-Z. Chọn: ");
                    StudentManager.sortStudents(Integer.parseInt(sc.nextLine()));
                    StudentManager.displayAll();
                    break;
                case 8: StudentManager.statistical(); break;
                case 9: System.out.println("Tạm biệt!"); break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 9);
    }
}