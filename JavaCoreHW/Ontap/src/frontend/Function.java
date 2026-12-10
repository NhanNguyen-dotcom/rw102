package frontend;

import backend.IQLCB;
import backend.QLCB;
import backend.controller.CanBoController;
import entity.*;

import java.util.List;
import java.util.Scanner;

public class Function {
    private CanBoController canBoController;
    private Scanner sc;

    public Function(){
        this.canBoController = new CanBoController();
        this.sc = new Scanner(System.in);
    }


    // them moi
    public void themMoi(){
        System.out.println("===== THÊM MỚI CÁN BỘ =====");
        System.out.print("Nhập họ tên: ");
        String hoTen;
        while (true){
            hoTen = sc.nextLine();
            // check đồ dài
            if(hoTen.length() < 5 || hoTen.length() > 50){
                System.out.println("Họ tên phải từ 5 đến 50 kí tự! Yêu cầu nhập lại!");
                continue;
            }

            // check họ tên đã tồn tại hay chưa
            boolean check = canBoController.existByName(hoTen);
            if(check){
                System.err.println("Họ tên đã tồn tại! Nhập lại.");
                continue;
            }
            break;
        }

        System.out.print("Nhập tuổi: ");
        int tuoi = 0;
        while (true){
            if(!sc.hasNextInt()){
                System.err.println("Vui lòng nhập số nguyên dương!");
                sc.nextLine();
            } else {
                tuoi = sc.nextInt();
                if(tuoi < 0 || tuoi > 150){
                    System.err.println("Vui lòng nhập số nguyên dương!");
                    sc.nextLine();}
                else
                    break;
            }
        }
        System.out.print("Chọn giới tính (1.NAM  2.NỮ  KHÁC): ");
        String gt = sc.nextLine();
        GioiTinh gioiTinh;
        switch (gt) {
            case "1" :
                gioiTinh = GioiTinh.NAM;
                break;
            case "2" :
                gioiTinh = GioiTinh.NU;
                break;
            default:
                gioiTinh = GioiTinh.KHAC;

        }
        System.out.print("Nhập địa chỉ: ");
        String diaChi;
        while (true){
            diaChi = sc.nextLine();
            if(diaChi.length() < 5 || diaChi.length() > 50){
                System.err.println("Địa chỉ phải từ 5 đến 50 kí tự! Yêu cầu nhập lại!");
                continue;
            }
            break;
        }
        // Chọn loại cán bộ:
        String congViec = null;
        int bac = 0;
        String nganh = null;
        CanBo canBo = null;
        System.out.print("Chọn loại cán bộ (1.Công nhân  2.Kỹ sư  khác(Nhân viên)): ");
        String choice = sc.nextLine();
        switch (choice) {
            case "1" :
                System.out.print("Nhập bậc: ");
                while (true){
                    if(!sc.hasNextInt()){
                        sc.nextLine();
                        System.err.println("Vui lòng nhập số nguyên dương!");
                    } else {
                        bac = sc.nextInt();
                        sc.nextLine();
                        if(bac < 1 || bac > 10){
                            System.err.println("Vui lòng nhập số >=1 và <=10");
                        } else {
                            break;
                        }
                    }
                }
                canBo = new CongNhan(hoTen, tuoi, gioiTinh, diaChi, Loai.CN, bac);
                break;
            case "2" :
                System.out.print("Nhập ngành đào tạo: ");
                while (true){
                    nganh = sc.nextLine();
                    if(nganh.length() < 5 || nganh.length() > 50){
                        System.err.println("Ngành đào tạo phải từ 5 đến 50 kí tự! Yêu cầu nhập lại!");
                        continue;
                    }
                    break;
                }
                canBo = new KySu(hoTen, tuoi, gioiTinh, diaChi, Loai.KS, nganh);
                break;
            default:
                System.out.print("Nhập công việc: ");
                while (true){
                    congViec = sc.nextLine();
                    if(congViec.length() < 5 || congViec.length() > 50){
                        System.err.println("Công việc phải từ 5 đến 50 kí tự! Yêu cầu nhập lại!");
                        continue;
                    }
                    break;
                }
                canBo = new NhanVien(hoTen, tuoi, gioiTinh, diaChi, Loai.NV, congViec);
        }
        //sau khi nhập thông tin thì sẽ được 1 canBo
        boolean check = canBoController.save(canBo);
        if(check){
            System.out.println("Thêm thành công!");
        } else {
            System.out.println("Thêm thất bại!");
        }
    }

    // hien thi
    public void hienThiToanBo(){
        // yêu cầu controller trả ra các cán bộ
        List<CanBo> canBos = canBoController.findAll();

        System.out.println("===== HIỂN THỊ TOÀN BỘ CÁN BỘ =====");
        System.out.println("+-------------------------+-----+----------+--------------------+");
        System.out.printf("|%25s|%5s|%10s|%20s|\n", "Họ tên", "Tuổi", "Giới Tính", "Địa chỉ");
        System.out.println("+-------------------------+-----+----------+--------------------+");
        for (CanBo cb : canBos){
            System.out.printf("|%25s|%5s|%10s|%20s|\n", cb.getHoTen(), cb.getTuoi(), cb.getGioiTinh(), cb.getDiaChi());
        }
        System.out.println("+-------------------------+-----+----------+--------------------+");
    }

    // tim kiem
    public void timKiem(){
        System.out.println("===== TÌM KIẾM THEO HỌ TÊN =====");
        System.out.println("Nhập họ tên cần tìm: ");
        String ten = sc.nextLine();
        List<CanBo> canBos = canBoController.findByName(ten);

        if(canBos.isEmpty()){
            System.out.println("Không có kết quả hiển thị tương ứng!");
        } else {
            System.out.println("+-------------------------+-----+----------+--------------------+");
            System.out.printf("|%25s|%5s|%10s|%20s|\n", "Họ tên", "Tuổi", "Giới Tính", "Địa chỉ");
            System.out.println("+-------------------------+-----+----------+--------------------+");
            for (CanBo cb : canBos){
                System.out.printf("|%25s|%5s|%10s|%20s|\n", cb.getHoTen(), cb.getTuoi(), cb.getGioiTinh(), cb.getDiaChi());
            }
            System.out.println("+-------------------------+-----+----------+--------------------+");
        }
    }

    //xoa
    public void deleteByName(){
        System.out.println("===== XOÁ CÁN BỘ THEO TÊN =====");
        System.out.print("Nhập tên cần xoá(nhập chính xác): ");
        String ten = sc.nextLine();
        boolean check = canBoController.deleteByName(ten);
        if(check){
            System.out.println("Xoá thành công!");
        } else {
            System.out.println("Xoá thất bại!");
        }
    }
    //update
    public void updateByName(){
        System.out.println("===== UPDATE ĐỊA CHỈ THEO TÊN =====");
        System.out.print("Nhập họ tên cần update: ");
        String ten = sc.nextLine();
        System.out.print("Nhập địa chỉ cần update: ");
        String diaChi = sc.nextLine();
        boolean check = canBoController.updateByName(ten, diaChi);
        if(check){
            System.out.println("Update thành công!");
        } else {
            System.out.println("Update thất bại!");
        }
    }

    public void menu(){
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== MỜI BẠN CHỌN CHỨC NĂNG =====");
            System.out.println("1. Thêm mới cán bộ.");
            System.out.println("2. Tìm kiếm theo họ tên.");
            System.out.println("3. Hiển thị toàn bộ các cán bộ.");
            System.out.println("4. Nhập vào tên của cán bộ và delete cán bộ đó.");
            System.out.println("5. Update tên địa chỉ theo tên(nhập đúng)");
            System.out.println("6. Thoát khỏi chương trình.");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    this.themMoi();
                    break;
                case "2":
                    this.timKiem();
                    break;
                case "3":
                    this.hienThiToanBo();
                    break;
                case "4":
                    this.deleteByName();
                    break;
                case "5":
                    this.updateByName();
                    break;
                case "6":
                    System.out.println("Thoát.");
                    System.exit(0);
                default:
            }
        }
}}
