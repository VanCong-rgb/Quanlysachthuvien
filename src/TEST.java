/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author LVC
 */
public class TEST {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Sach> danhSach = new ArrayList<>();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static {
        danhSach.add(new SachGiaoKhoa("SGK01", LocalDate.parse("10/12/2026", formatter), 20000, 5, "NXB Giáo Dục", "moi"));
        danhSach.add(new SachGiaoKhoa("SGK02", LocalDate.parse("11/12/2026", formatter), 20000, 4, "NXB Giáo Dục", "cu"));
        danhSach.add(new SachThamKhao("STK01", LocalDate.parse("11/12/2026", formatter), 50000, 2, "NXB Trẻ", 10000));
    }
    static LocalDate nhapNgay() {
        System.out.print("Nhap ngay (dd/MM/yyyy): ");
        return LocalDate.parse(sc.nextLine(), formatter);
    }

    static void nhapSachGiaoKhoa() {
        System.out.print("Nhap ma sach: ");
        String ma = sc.nextLine();
        LocalDate ngay = nhapNgay();
        System.out.print("Nhap don gia: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        int sl = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        String nxb = sc.nextLine();
        System.out.print("Nhap tinh trang (moi/cu): ");
        String tinhTrang = sc.nextLine();

        SachGiaoKhoa sgk = new SachGiaoKhoa(ma, ngay, gia, sl, nxb, tinhTrang);
        danhSach.add(sgk);
        System.out.println("Them sach giao khoa thanh cong!");
    }

    static void nhapSachThamKhao() {
        System.out.print("Nhap ma sach: ");
        String ma = sc.nextLine();
        LocalDate ngay = nhapNgay();
        System.out.print("Nhap don gia: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        int sl = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        String nxb = sc.nextLine();
        System.out.print("Nhap thue: ");
        double thue = Double.parseDouble(sc.nextLine());

        SachThamKhao stk = new SachThamKhao(ma, ngay, gia, sl, nxb, thue);
        danhSach.add(stk);
        System.out.println("Them sach tham khao thanh cong!");
    }

    static void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (Sach s : danhSach) {
            s.hienThi();
            System.out.println("-------------------------");
        }
    }

    static void tongSachGiaoKhoa() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        System.out.println("Tong thanh tien sach giao khoa: " + tong);
    }

    static void tongSachThamKhao() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        System.out.println("Tong thanh tien sach tham khao: " + tong);
    }

    static void trungBinhDonGia() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Chua co sach tham khao!");
        } else {
            System.out.println("Trung binh don gia sach tham khao: " + (tong / dem));
        }
    }

    static void timSachNXBX() {
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase("X")) {
                s.hienThi();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong co sach giao khoa cua NXB X!");
        }
    }

    static void tongTienTatCaSach() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        System.out.println("Tong thanh tien tat ca cac cuon sach trong thu vien: " + tong);
    }

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach");
            System.out.println("4. Tong thanh tien sach giao khoa");
            System.out.println("5. Tong thanh tien sach tham khao");
            System.out.println("6. Trung binh don gia sach tham khao");
            System.out.println("7. Xuat sach giao khoa cua NXB X");
            System.out.println("8. Tong thanh tien tat ca sach trong thu vien");
            System.out.println("9. Thoat");
            System.out.print("Moi ban chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    nhapSachGiaoKhoa();
                    break;
                case 2:
                    nhapSachThamKhao();
                    break;
                case 3:
                    xuatDanhSach();
                    break;
                case 4:
                    tongSachGiaoKhoa();
                    break;
                case 5:
                    tongSachThamKhao();
                    break;
                case 6:
                    trungBinhDonGia();
                    break;
                case 7:
                    timSachNXBX();
                    break;
                case 8:
                    tongTienTatCaSach();
                    break;
                case 9:
                    System.out.println("Ket thuc chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 9);
        sc.close();
    }
}