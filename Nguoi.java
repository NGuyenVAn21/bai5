package khupho;

public class Nguoi {
    private String hoTen248;
    private int namSinh248;
    private String ngheNghiep248;

    public Nguoi(String hoTen248, int namSinh248, String ngheNghiep248) {
        this.hoTen248 = hoTen248;
        this.namSinh248 = namSinh248;
        this.ngheNghiep248 = ngheNghiep248;
    }

    public int getNamSinh248() {
        return namSinh248;
    }

    public void hienThiThongTin248() {
        System.out.println("Họ tên: " + hoTen248);
        System.out.println("Năm sinh: " + namSinh248);
        System.out.println("Nghề nghiệp: " + ngheNghiep248);
    }
}
