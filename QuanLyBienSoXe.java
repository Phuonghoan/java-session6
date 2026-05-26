import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class QuanLyBienSoXe {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> danhSachBienSo = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("**************** QUẢN LÝ BIỂN SỐ XE ****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    themBienSo();
                    break;

                case 2:
                    hienThiDanhSach();
                    break;

                case 3:
                    timKiemBienSo();
                    break;

                case 4:
                    timTheoMaTinh();
                    break;

                case 5:
                    sapXepBienSo();
                    break;

                case 6:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập lại.");
            }

            System.out.println();

        } while (choice != 6);
    }

    // Chức năng 1: Thêm biển số xe
    public static void themBienSo() {
        System.out.print("Nhập số lượng biển số xe cần thêm: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập biển số xe thứ " + (i + 1) + ": ");
            String bienSo = scanner.nextLine().trim().toUpperCase();

            danhSachBienSo.add(bienSo);
        }

        System.out.println("Đã thêm biển số xe thành công.");
    }

    // Chức năng 2: Hiển thị danh sách biển số xe
    public static void hienThiDanhSach() {
        if (danhSachBienSo.isEmpty()) {
            System.out.println("Danh sách biển số xe đang trống.");
        } else {
            System.out.println("--- DANH SÁCH BIỂN SỐ XE ---");

            for (int i = 0; i < danhSachBienSo.size(); i++) {
                System.out.println((i + 1) + ". " + danhSachBienSo.get(i));
            }
        }
    }

    // Chức năng 3: Tìm kiếm chính xác biển số xe
    public static void timKiemBienSo() {
        if (danhSachBienSo.isEmpty()) {
            System.out.println("Danh sách biển số xe đang trống.");
            return;
        }

        System.out.print("Nhập biển số xe cần tìm: ");
        String bienSoCanTim = scanner.nextLine().trim().toUpperCase();

        boolean found = false;

        for (String bienSo : danhSachBienSo) {
            if (bienSo.equals(bienSoCanTim)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Tìm thấy biển số xe: " + bienSoCanTim);
        } else {
            System.out.println("Không tìm thấy biển số xe.");
        }
    }

    // Chức năng 4: Tìm biển số xe theo mã tỉnh
    public static void timTheoMaTinh() {
        if (danhSachBienSo.isEmpty()) {
            System.out.println("Danh sách biển số xe đang trống.");
            return;
        }

        System.out.print("Nhập mã tỉnh cần tìm: ");
        String maTinh = scanner.nextLine().trim();

        boolean found = false;

        System.out.println("--- BIỂN SỐ XE CÓ MÃ TỈNH " + maTinh + " ---");

        for (String bienSo : danhSachBienSo) {
            if (bienSo.startsWith(maTinh)) {
                System.out.println(bienSo);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy biển số xe thuộc mã tỉnh này.");
        }
    }

    // Chức năng 5: Sắp xếp biển số xe tăng dần
    public static void sapXepBienSo() {
        if (danhSachBienSo.isEmpty()) {
            System.out.println("Danh sách biển số xe đang trống.");
        } else {
            Collections.sort(danhSachBienSo);

            System.out.println("Đã sắp xếp biển số xe tăng dần.");
            System.out.println("--- DANH SÁCH SAU KHI SẮP XẾP ---");

            for (String bienSo : danhSachBienSo) {
                System.out.println(bienSo);
            }
        }
    }
}