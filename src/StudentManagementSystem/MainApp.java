package StudentManagementSystem;
import java.util.Scanner;

public class MainApp {
    private static Scanner sc = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm SV  2. Hiển thị  3. Tìm kiếm  4. Cập nhật");
            System.out.println("5. Xóa SV   6. Xếp loại  7. Sắp xếp   8. Thống kê  9. Thoát");
            System.out.print("Chọn (1-9): ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: inputStudent(); break;
                case 2: manager.displayAll(); break;
                case 5:
                    System.out.print("Nhập mã SV cần xóa: ");
                    if(manager.deleteStudent(sc.nextLine())) System.out.println("Thành công!");
                    else System.out.println("Không tìm thấy!");
                    break;
                case 7: manager.sortByScore(); manager.displayAll(); break;
                case 8: manager.showStatistics(); break;
            }
        } while (choice != 9);
    }

    private static void inputStudent() {
        try {
            System.out.print("Mã SV: "); String id = sc.nextLine();
            System.out.print("Tên: "); String name = sc.nextLine();
            System.out.print("Tuổi (18-30): "); int age = Integer.parseInt(sc.nextLine());
            System.out.print("Toán - Lý - Hóa: ");
            double m = Double.parseDouble(sc.next()), p = Double.parseDouble(sc.next()), c = Double.parseDouble(sc.next());
            sc.nextLine();
            Student s = new Student(id, name, age, "Nam", m, p, c);
            if(manager.addStudent(s)) System.out.println("Đã thêm.");
            else System.out.println("Mã trùng hoặc mảng đầy.");
        } catch (Exception e) { System.out.println("Lỗi nhập liệu!"); }
    }
}
