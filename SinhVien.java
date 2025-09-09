import java.util.Scanner;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;

    // Biến tĩnh để đếm số sinh viên
    private static int soLuong = 0;

    // Constructor
    public SinhVien(String maSV, String hoTen, int tuoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        soLuong++;
    }

    // Hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Mã SV: " + maSV + " | Họ tên: " + hoTen + " | Tuổi: " + tuoi);
    }

    // Phương thức tĩnh hiển thị tổng số sinh viên
    public static void hienThiSoLuong() {
        System.out.println("Tổng số sinh viên: " + soLuong);
    }
}

// Class Main (không public)
class Main {
    public static void main(String[] args) {
        // Tạo sinh viên bằng constructor
        SinhVien sv1 = new SinhVien("SV001", "Nguyễn Văn A", 20);
        SinhVien sv2 = new SinhVien("SV002", "Trần Thị B", 21);

        // In thông tin từng sinh viên
        sv1.hienThiThongTin();
        sv2.hienThiThongTin();

        // Tạo thêm sinh viên nữa
        SinhVien sv3 = new SinhVien("SV003", "Lê Văn C", 22);
        sv3.hienThiThongTin();

        // Hiển thị tổng số sinh viên
        SinhVien.hienThiSoLuong();
    }
}
