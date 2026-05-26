import java.util.Scanner;

public class QuanLyNguoiDung {
    static Scanner scanner = new Scanner(System.in);

    static String hoTen = "";
    static String email = "";
    static String soDienThoai = "";
    static String matKhau = "";

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("**************** QUẢN LÝ NGƯỜI DÙNG ****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    nhapThongTin();
                    break;

                case 2:
                    chuanHoaHoTen();
                    break;

                case 3:
                    kiemTraEmail();
                    break;

                case 4:
                    kiemTraSoDienThoai();
                    break;

                case 5:
                    kiemTraMatKhau();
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

    // Chức năng 1: Nhập thông tin người dùng
    public static void nhapThongTin() {
        System.out.print("Nhập họ và tên: ");
        hoTen = scanner.nextLine();

        System.out.print("Nhập email: ");
        email = scanner.nextLine();

        System.out.print("Nhập số điện thoại: ");
        soDienThoai = scanner.nextLine();

        System.out.print("Nhập mật khẩu: ");
        matKhau = scanner.nextLine();

        System.out.println("Đã nhập thông tin người dùng thành công.");
    }

    // Chức năng 2: Chuẩn hóa họ tên
    public static void chuanHoaHoTen() {
        if (hoTen.isEmpty()) {
            System.out.println("Chưa có dữ liệu họ tên.");
            return;
        }

        hoTen = hoTen.trim().toLowerCase();

        String[] words = hoTen.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            String firstChar = word.substring(0, 1).toUpperCase();
            String remainingChars = word.substring(1);
            result.append(firstChar).append(remainingChars).append(" ");
        }

        hoTen = result.toString().trim();

        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
    }

    // Chức năng 3: Kiểm tra email hợp lệ
    public static void kiemTraEmail() {
        if (email.isEmpty()) {
            System.out.println("Chưa có dữ liệu email.");
            return;
        }

        String regexEmail = "^[a-zA-Z0-9._]+@[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)*\\.[a-zA-Z]{2,6}$";

        if (email.matches(regexEmail)) {
            System.out.println("Email hợp lệ.");
        } else {
            System.out.println("Email không hợp lệ.");
        }
    }

    // Chức năng 4: Kiểm tra số điện thoại Việt Nam hợp lệ
    public static void kiemTraSoDienThoai() {
        if (soDienThoai.isEmpty()) {
            System.out.println("Chưa có dữ liệu số điện thoại.");
            return;
        }

        String regexPhone = "^(03|05|07|08|09)[0-9]{8}$";

        if (soDienThoai.matches(regexPhone)) {
            System.out.println("Số điện thoại hợp lệ.");
        } else {
            System.out.println("Số điện thoại không hợp lệ.");
        }
    }

    // Chức năng 5: Kiểm tra mật khẩu hợp lệ
    public static void kiemTraMatKhau() {
        if (matKhau.isEmpty()) {
            System.out.println("Chưa có dữ liệu mật khẩu.");
            return;
        }

        boolean coChuHoa = false;
        boolean coChuThuong = false;
        boolean coChuSo = false;
        boolean coKyTuDacBiet = false;

        for (int i = 0; i < matKhau.length(); i++) {
            char ch = matKhau.charAt(i);

            if (Character.isUpperCase(ch)) {
                coChuHoa = true;
            } else if (Character.isLowerCase(ch)) {
                coChuThuong = true;
            } else if (Character.isDigit(ch)) {
                coChuSo = true;
            } else {
                coKyTuDacBiet = true;
            }
        }

        if (matKhau.length() >= 8 && coChuHoa && coChuThuong && coChuSo && coKyTuDacBiet) {
            System.out.println("Mật khẩu hợp lệ.");
        } else {
            System.out.println("Mật khẩu không hợp lệ.");
        }
    }
}