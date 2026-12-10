package backend;

import entity.*;
import utils.JDBCUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QLCB implements IQLCB{

    private Scanner sc = new Scanner(System.in);

    @Override
    public void themMoi() {
        Connection conn = null;
        String sql = "";
        PreparedStatement statement = null;

        System.out.println("===== THÊM MỚI CÁN BỘ =====");
        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();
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
        String diaChi = sc.nextLine();

        // Chọn loại cán bộ:
        String column = null;
        String value = null;
        String congViec = null;
        int bac = 0;
        String nganh = null;

        System.out.print("Chọn loại cán bộ (1.Công nhân  2.Kỹ sư  khác(Nhân viên)): ");
        String choice = sc.nextLine();
        switch (choice) {
            case "1" :
                System.out.print("Nhập bậc: ");
                while (true){
                    if(!sc.hasNextInt()){
                        sc.nextLine();
                        System.out.println("Vui lòng nhập số nguyên dương!");
                    } else {
                        bac = sc.nextInt();
                        sc.nextLine();
                        if(bac <= 1 || bac >= 10){
                            System.out.println("Vui lòng nhập số >=1 và <=10");
                        } else {
                            break;
                        }
                    }
                }
                column = "bac";
                value = "'CN', " + bac;
                break;
            case "2" :
                System.out.print("Nhập ngành đào tạo: ");
                nganh = sc.nextLine();
                column = "nganh";
                value = "'KS', " + nganh;
                break;
            default:
                System.out.print("Nhập công việc: ");
                congViec = sc.nextLine();
                column = "cong_viec";
                value = "'NV', " + congViec;
        }

        sql = String.format("INSERT INTO can_bo (ho_ten, tuoi, gioi_tinh, dia_chi, loai, %s) VALUES (?, ?, ?, ?, %s)", column, value);
        try {
            conn = JDBCUtils.getConnection();
            statement = conn.prepareStatement(sql);
            statement.setString(1, hoTen);
            statement.setInt(2, tuoi);
            statement.setString(3, gioiTinh.name());
            statement.setString(4, diaChi);

            int c = statement.executeUpdate();
            if(c > 0){
                System.out.println("Thêm thành công!");
            } else {
                System.out.println("Thêm thất bại!");
            }
        } catch (Exception e){

        } finally {//cụm này luôn thực hiện cuối cùng
            JDBCUtils.closeConnection();
        }
    }

    @Override
    public void timKiemTheoTen() {
        System.out.println("===== TÌM KIẾM THEO HỌ TÊN =====");
        System.out.println("Nhập họ tên cần tìm: ");
        String ten = sc.nextLine();
        List<CanBo> canBos = new ArrayList<>();
        try {
            //Bước 1: lấy dữ liệu từ DB
            //tạo kết nối đến database
            Connection connection = JDBCUtils.getConnection();
            String sql = "select * from can_bo where ho_ten like ?"; // ? là tham số
            PreparedStatement statement = connection.prepareStatement(sql);// hỗ trợ câu sql có tham số
            statement.setString(1, "%" + ten + "%");

            ResultSet resultSet = statement.executeQuery();//thực thi câu query sau
            while (resultSet.next()){ //chuyển từ resultset sang list cán bộ
                String hoTen = resultSet.getString("ho_ten"); //lấy dữ liệu theo tên cột hoặc vị trí
                int tuoi = resultSet.getInt("tuoi");
                String gt = resultSet.getString("gioi_tinh");
                GioiTinh gioiTinh = GioiTinh.valueOf(gt);
                String diaChi = resultSet.getString("dia_chi");
                String loaiString = resultSet.getString("loai");
                Loai loai = Loai.valueOf(loaiString);
                if(loai == Loai.CN){
                    int bac = resultSet.getInt("bac");
                    CanBo cn = new CongNhan(hoTen, tuoi, gioiTinh, diaChi, Loai.CN, bac);
                    canBos.add(cn);
                } else if (loai == Loai.KS) {
                    String nganhDaoTao = resultSet.getString("nganh");
                    CanBo ks = new KySu(hoTen, tuoi, gioiTinh, diaChi, Loai.KS, nganhDaoTao);
                    canBos.add(ks);
                } else if (loai == Loai.NV) {
                    String congViec = resultSet.getString("cong_viec");
                    CanBo nv = new NhanVien(hoTen, tuoi, gioiTinh, diaChi, Loai.NV, congViec);
                    canBos.add(nv);}
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {//cụm này luôn thực hiện cuối cùng
            JDBCUtils.closeConnection();
        }



        //hiển thị thông tin
        System.out.println("+-------------------------+-----+----------+--------------------+");
        System.out.printf("|%25s|%5s|%10s|%20s|\n", "Họ tên", "Tuổi", "Giới Tính", "Địa chỉ");
        System.out.println("+-------------------------+-----+----------+--------------------+");
        for (CanBo cb : canBos){
            System.out.printf("|%25s|%5s|%10s|%20s|\n", cb.getHoTen(), cb.getTuoi(), cb.getGioiTinh(), cb.getDiaChi());
        }
        System.out.println("+-------------------------+-----+----------+--------------------+");

    }

    @Override
    public void hienThiToanBo() {
        List<CanBo> canBos = new ArrayList<>();
        try {
            //Bước 1: lấy dữ liệu từ DB
            //tạo kết nối đến database
            Connection connection = JDBCUtils.getConnection();
            String sql = "select * from can_bo";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);//thực thi câu query
            while (resultSet.next()){ //chuyển từ resultset sang list cán bộ
                String hoTen = resultSet.getString("ho_ten"); //lấy dữ liệu theo tên cột hoặc vị trí
                int tuoi = resultSet.getInt("tuoi");
                String gt = resultSet.getString("gioi_tinh");
                GioiTinh gioiTinh = GioiTinh.valueOf(gt);
                String diaChi = resultSet.getString("dia_chi");
                String loaiString = resultSet.getString("loai");
                Loai loai = Loai.valueOf(loaiString);
                if(loai == Loai.CN){
                    int bac = resultSet.getInt("bac");
                    CanBo cn = new CongNhan(hoTen, tuoi, gioiTinh, diaChi, Loai.CN, bac);
                    canBos.add(cn);
                } else if (loai == Loai.KS) {
                    String nganhDaoTao = resultSet.getString("nganh");
                    CanBo ks = new KySu(hoTen, tuoi, gioiTinh, diaChi, Loai.KS, nganhDaoTao);
                    canBos.add(ks);
                } else if (loai == Loai.NV) {
                    String congViec = resultSet.getString("cong_viec");
                    CanBo nv = new NhanVien(hoTen, tuoi, gioiTinh, diaChi, Loai.NV, congViec);
                    canBos.add(nv);}
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {//cụm này luôn thực hiện cuối cùng
            JDBCUtils.closeConnection();
        }


        //bước 2: hiển thị dữ liệu
        System.out.println("===== HIỂN THỊ TOÀN BỘ CÁN BỘ =====");
        System.out.println("+-------------------------+-----+----------+--------------------+");
        System.out.printf("|%25s|%5s|%10s|%20s|\n", "Họ tên", "Tuổi", "Giới Tính", "Địa chỉ");
        System.out.println("+-------------------------+-----+----------+--------------------+");
        for (CanBo cb : canBos){
            System.out.printf("|%25s|%5s|%10s|%20s|\n", cb.getHoTen(), cb.getTuoi(), cb.getGioiTinh(), cb.getDiaChi());
        }
        System.out.println("+-------------------------+-----+----------+--------------------+");
    }

    @Override
    public void xoaTheoTen() {
        System.out.println("===== XOÁ CÁN BỘ THEO TÊN =====");
        System.out.print("Nhập tên cần xoá(nhập chính xác): ");
        String ten = sc.nextLine();

        try {
            Connection connection = JDBCUtils.getConnection();
            String sql = "DELETE FROM can_bo WHERE ho_ten like ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ten);

            int c = preparedStatement.executeUpdate();
            if(c > 0){
                System.out.println("Xoá thành công!");
            } else {
                System.out.println("Xoá không thành công!");
            }
        }catch (Exception e){
            e.printStackTrace();// hiển thị ra lỗi
        } finally {//cụm này luôn thực hiện cuối cùng
            JDBCUtils.closeConnection();
        }
    }

    @Override
    public void updateDiaChiTheoTen() {
        System.out.println("===== UPDATE ĐỊA CHỈ THEO TÊN =====");
        System.out.print("Nhập họ tên cần update: ");
        String ten = sc.nextLine();
        System.out.print("Nhập địa chỉ cần update: ");
        String diaChi = sc.nextLine();

        try {
            Connection connection = JDBCUtils.getConnection();
            String sql = "update can_bo set dia_chi = ? where ho_ten = ?;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ten);

            int c = preparedStatement.executeUpdate();
            if(c > 0){
                System.out.println("Update thành công!");
            } else {
                System.out.println("Update không thành công!");
            }
        }catch (Exception e){
            e.printStackTrace();// hiển thị ra lỗi
        } finally {//cụm này luôn thực hiện cuối cùng
            JDBCUtils.closeConnection();
        }
    }
}
