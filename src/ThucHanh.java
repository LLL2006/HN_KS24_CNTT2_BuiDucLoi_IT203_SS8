import java.util.Scanner;

public class ThucHanh {
    static class Student{
        private String id;
        private String name;
        private double score;

        public Student() {}

        public Student(String id, String name, double score) {
            this.id = id;
            this.name = name;
            this.score = score;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getScore() {
            return score;
        }

        public void setScore(double score) {
            this.score = score;
        }

        public String getRank() {
            if(this.score >= 8.0) return "Gioi";
            if(this.score >= 6.5) return "Kha";
            return "Trung Binh";
        }

        public String toString() {
            return String.format("ID: %-7s | Tên: %-15s | Điểm: %-5.1f | Học lực: %-10s",
                    id, name, score, getRank());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int choice;
        int count = 0;
        do{
            System.out.println("""
                    \n===== QUẢN LÝ ĐIỂM SINH VIÊN =====
                    1. Nhập danh sách sinh viên\s
                    2. Hiển thị danh sách sinh viên\s
                    3. Tìm kiếm sinh viên theo Học lực\s
                    4. Sắp xếp theo học lực giảm dần
                    5. Thoát\s
                    ==================================
                    
                    """);
            System.out.print("Nhập lựa chọn của bạn : ");

            while (!sc.hasNextInt()) {
                System.out.print("Vui lòng chọn số(1 - 5): ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên muốn thêm: ");
                    int n = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên thứ " + (count + 1));

                        String id;
                        while (true) {
                            System.out.print("Nhập mã SV (VD: SV001): ");
                            id = sc.nextLine();
                            if (id.matches("SV\\d{3}")) break;
                            System.out.println("Mã phải bắt đầu bằng 'SV' và có 3 chữ số ở sau");
                        }

                        System.out.print("Nhập họ tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập điểm TB: ");
                        double score = Double.parseDouble(sc.nextLine());

                        students[count++] = new Student(id, name, score);
                        System.out.println("Thêm thành công");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("Danh sách trống");
                    } else {
                        System.out.println("\nDanh sách sinh viên:");
                        for (int i = 0; i < count; i++) {
                            System.out.println(students[i].toString());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập học lực cần tìm (Gioi/Kha/Trung Binh): ");
                    String searchRank = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (students[i].getRank().equals(searchRank)) {
                            System.out.println(students[i].toString());
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy sinh viên nào xếp loại: " + searchRank);
                    break;

                case 4:
                    for (int i = 0; i < count - 1; i++) {
                        for (int j = i + 1; j < count; j++) {
                            if (students[i].getScore() < students[j].getScore()) {
                                Student temp = students[i];
                                students[i] = students[j];
                                students[j] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp học lực giảm dần");
                    break;

                case 5:
                    System.out.println("Thoát Menu");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 5);
    }
}
