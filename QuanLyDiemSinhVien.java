import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class QuanLyDiemSinhVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> danhSachDiem = new ArrayList<>();

        int choice;

        do {
            System.out.println("**************** QUẢN LÝ ĐIỂM SV ****************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = scanner.nextInt();

                    danhSachDiem.clear();

                    for (int i = 0; i < n; i++) {
                        double diem;

                        do {
                            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                            diem = scanner.nextDouble();

                            if (diem < 0 || diem > 10) {
                                System.out.println("Điểm không hợp lệ. Vui lòng nhập lại từ 0 đến 10.");
                            }
                        } while (diem < 0 || diem > 10);

                        danhSachDiem.add(diem);
                    }

                    System.out.println("Đã nhập danh sách điểm thành công.");
                    break;

                case 2:
                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu điểm.");
                    } else {
                        System.out.println("--- Danh sách điểm sinh viên ---");
                        for (int i = 0; i < danhSachDiem.size(); i++) {
                            System.out.println("Sinh viên " + (i + 1) + ": " + danhSachDiem.get(i));
                        }
                    }
                    break;

                case 3:
                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu điểm.");
                    } else {
                        double tong = 0;

                        for (double diem : danhSachDiem) {
                            tong += diem;
                        }

                        double diemTrungBinh = tong / danhSachDiem.size();

                        System.out.printf("Điểm trung bình của các sinh viên: %.2f\n", diemTrungBinh);
                    }
                    break;

                case 4:
                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu điểm.");
                    } else {
                        double max = danhSachDiem.get(0);
                        double min = danhSachDiem.get(0);

                        for (double diem : danhSachDiem) {
                            if (diem > max) {
                                max = diem;
                            }

                            if (diem < min) {
                                min = diem;
                            }
                        }

                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 5:
                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu điểm.");
                    } else {
                        int dat = 0;
                        int truot = 0;

                        for (double diem : danhSachDiem) {
                            if (diem >= 5) {
                                dat++;
                            } else {
                                truot++;
                            }
                        }

                        System.out.println("Số sinh viên đạt: " + dat);
                        System.out.println("Số sinh viên trượt: " + truot);
                    }
                    break;

                case 6:
                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu điểm.");
                    } else {
                        Collections.sort(danhSachDiem);

                        System.out.println("--- Danh sách điểm sau khi sắp xếp tăng dần ---");
                        for (double diem : danhSachDiem) {
                            System.out.print(diem + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 7:
                    if (danhSachDiem.isEmpty()) {
                        System.out.println("Chưa có dữ liệu điểm.");
                    } else {
                        int gioiVaXuatSac = 0;

                        for (double diem : danhSachDiem) {
                            if (diem >= 8) {
                                gioiVaXuatSac++;
                            }
                        }

                        System.out.println("Số sinh viên giỏi và xuất sắc: " + gioiVaXuatSac);
                    }
                    break;

                case 8:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập lại.");
                    break;
            }

            System.out.println();

        } while (choice != 8);

        scanner.close();
    }
}