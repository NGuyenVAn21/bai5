package khupho;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.Year;

public class KhuPho {
    private ArrayList<HoDan> danhSachHoDan248 = new ArrayList<>();
    private Scanner sc248 = new Scanner(System.in);

    // Nhập danh sách hộ dân
    public void nhapHoDan248() {
        System.out.print("Nhập số hộ dân: ");
        int n = Integer.parseInt(sc248.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("=== Nhập hộ dân thứ " + (i + 1) + " ===");
            System.out.print("Nhập số nhà: ");
            String soNha = sc248.nextLine();
            System.out.print("Nhập số thành viên: ");
            int soTV = Integer.parseInt(sc248.nextLine());

            ArrayList<Nguoi> dsNguoi = new ArrayList<>();
            for (int j = 0; j < soTV; j++) {
                System.out.println(" -- Thành viên " + (j + 1) + " -- ");
                System.out.print("Họ tên: ");
                String hoTen = sc248.nextLine();
                System.out.print("Năm sinh: ");
                int namSinh = Integer.parseInt(sc248.nextLine());
                System.out.print("Nghề nghiệp: ");
                String nghe = sc248.nextLine();
                dsNguoi.add(new Nguoi(hoTen, namSinh, nghe));
            }
            danhSachHoDan248.add(new HoDan(soTV, soNha, dsNguoi));
        }
    }

    // Hiển thị thông tin hộ có người >= 80 tuổi
    public void hienThiNguoiThuoctho248() {
        int namHienTai = Year.now().getValue();
        System.out.println("=== Các hộ có người >= 80 tuổi ===");
        for (HoDan hd : danhSachHoDan248) {
            for (Nguoi n : hd.getDanhSachNguoi248()) {
                int tuoi = namHienTai - n.getNamSinh248();
                if (tuoi >= 80) {
                    hd.hienThiThongTin248();
                    System.out.println(">>> Có người thượng thọ " + tuoi + " tuổi.");
                    System.out.println("=======================");
                    break; // chỉ cần hiển thị hộ 1 lần
                }
            }
        }
    }

    public static void main(String[] args) {
        KhuPho kp = new KhuPho();
        kp.nhapHoDan248();
        kp.hienThiNguoiThuoctho248();
    }
}
