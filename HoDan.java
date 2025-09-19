package khupho;

import java.util.ArrayList;

public class HoDan {
    private int soThanhVien248;
    private String soNha248;
    private ArrayList<Nguoi> danhSachNguoi248;

    public HoDan(int soThanhVien248, String soNha248, ArrayList<Nguoi> danhSachNguoi248) {
        this.soThanhVien248 = soThanhVien248;
        this.soNha248 = soNha248;
        this.danhSachNguoi248 = danhSachNguoi248;
    }

    public ArrayList<Nguoi> getDanhSachNguoi248() {
        return danhSachNguoi248;
    }

    public void hienThiThongTin248() {
        System.out.println("Số nhà: " + soNha248);
        System.out.println("Số thành viên: " + soThanhVien248);
        for (Nguoi n : danhSachNguoi248) {
            n.hienThiThongTin248();
            System.out.println("---------------");
        }
    }
}
