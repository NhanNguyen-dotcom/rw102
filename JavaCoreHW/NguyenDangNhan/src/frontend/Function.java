package frontend;

import backend.controller.MajorController;
import backend.controller.StudentController;
import entity.Major;
import entity.Student;

import java.security.spec.RSAOtherPrimeInfo;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Function {
    Scanner sc = new Scanner(System.in);
    private StudentController controller;
    private MajorController majorController;
    public Function(){
        this.controller = new StudentController();
        this.majorController = new MajorController();
    }

    //Hiển thị thông tin
    public void findAll(){
        System.out.println("===== CHỨC NĂNG HIỂN THỊ THÔNG TIN =====");
        List<Student> students = controller.findAll();
        System.out.println("+-----+-------------------------+-----------------------------------+---------------+--------------------+");
        System.out.printf("|%5s|%25s|%35s|%15s|%20s|\n", "ID", "FullName", "Email", "Date Of Birth", "Major Name");
        System.out.println("+-----+-------------------------+-----------------------------------+---------------+--------------------+");
        for(Student stu : students){
            System.out.printf("|%5s|%25s|%35s|%15s|%20s|\n", stu.getId(), stu.getFullName(), stu.getEmail(), stu.getDate(), Objects.nonNull(stu.getMajor()) ? stu.getMajor().getMajorName() : "");
        }
        System.out.println("+-----+-------------------------+-----------------------------------+---------------+--------------------+");
    }

    //Thêm mới sinh viên:
    public void create(){
        System.out.println("===== CHỨC NĂNG THÊM MỚI ACCOUNT =====");
        Student student = new Student();

        //fullname
        while (true){
            System.out.println("Nhập fullname: ");
            String fullName = sc.nextLine();
            if(fullName.trim().length() < 5 || fullName.trim().length() > 50){
                System.err.println("Nhập username dài từ 5-50 kí tự");
                continue;
            }
            student.setFullName(fullName);
            break;
        }

        //email
        while (true){
            System.out.println("Nhập email: ");
            String email = sc.nextLine();
            if(email.trim().length() < 5 || email.trim().length() > 50){
                System.err.println("Nhập username dài từ 5-50 kí tự");
                continue;
            }
            if(!email.matches("^[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+$")){
                System.err.println("Email không đúng định dạng!");
                continue;
            }
            if(controller.checkEmailExists(email, null)){
                System.err.println("Email đã tồn tại!");
                continue;
            }
            student.setEmail(email);
            break;
        }

        //date
        while (true) {
            try {
                System.out.print("Nhập ngày sinh (yyyy-MM-dd): ");
                LocalDate date = LocalDate.parse(sc.nextLine());
                student.setDate(date);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Ngày sinh không hợp lệ! Vui lòng nhập lại.");
            }
        }

        //Major
        while (true){
            Major major = null;
            List<Major> majors = majorController.findAll();
            System.out.println("Chọn ID ngành muốn thêm vào: ");
            for(Major ma : majors){
                System.out.printf("ID: %s - MajorName: %s\n", ma.getMajorId(), ma.getMajorName());
            }
            if(sc.hasNextInt()){
                int majorId = sc.nextInt();
                sc.nextLine();

                for(Major ma : majors){
                    if(ma.getMajorId() == majorId){
                        major = ma;
                        break;
                    }
                }
                if(Objects.isNull(major)){
                    System.out.println("DepartmentID không tồn tại. Nhập lại: ");
                } else {
                    student.setMajor(major);
                    break;
                }
            } else {
                System.out.println("Chọn sai. Chọn lại ngành!");
                sc.nextLine();
            }
        }
        boolean check = controller.create(student);
        if(check){
            System.out.println("Thêm thành công!");
        } else {
            System.out.println("Thêm thất bại");
        }


    }

    //Cập nhật chuyên ngành
    public void update(){
        System.out.println("===== UPDATE CHUYÊN NGÀNH =====");
        System.out.println("Nhập ID sinh viên muốn update chuyên ngành: ");
        int id = 0;
        while (true){
            if(sc.hasNextInt()){
                id = sc.nextInt();
                sc.nextLine();
                if(id <= 0){
                    System.err.println("Vui lòng nhập lại!");
                } else {
                    if(!controller.checkIdExists(id)){
                        System.err.println("Id không tồn tại, Vui lòng nhập lại!");
                    } else {
                        break;
                    }
                }
            }
            else {
                System.err.println("Vui lòng nhập lại!");
                sc.nextLine();
            }
        }
        Major major = null;
        while (true){
            Student student = new Student();
            List<Major> majors = majorController.findAll();
            System.out.println("Nhập ID ngành mới : ");
            for(Major ma : majors){
                System.out.printf("ID: %s - MajorName: %s\n", ma.getMajorId(), ma.getMajorName());
            }
            if(sc.hasNextInt()){
                int majorId = sc.nextInt();
                sc.nextLine();

                for(Major ma : majors){
                    if(ma.getMajorId() == majorId){
                        major = ma;
                        break;
                    }
                }
                if(Objects.isNull(major)){
                    System.out.println("DepartmentID không tồn tại. Nhập lại: ");
                } else {
                    student.setMajor(major);
                    break;
                }
            } else {
                System.out.println("Chọn sai. Chọn lại ngành!");
                sc.nextLine();
            }
        }
        boolean check = controller.update(id, major.getMajorId(), major.getMajorName());
        if(check){
            System.out.println("Update thành công!");
        } else {
            System.out.println("Update thất bại");
        }
    }

    //Xoá sinh viên theo ID
    public void delete(){
        System.out.println("===== XOÁ SINH VIÊN THEO ID =====");
        System.out.println("Nhập ID sinh viên cần xoá: ");
        int id = 0;
        while (true){
            if(sc.hasNextInt()){
                id = sc.nextInt();
                sc.nextLine();
                if(id <= 0){
                    System.err.println("Vui lòng nhập lại!");
                } else {
                    if(!controller.checkIdExists(id)){
                        System.err.println("Id không tồn tại, Vui lòng nhập lại!");
                    } else {
                        break;
                    }
                }
            }
            else {
                System.err.println("Vui lòng nhập lại!");
                sc.nextLine();
            }
        }
        boolean canDelete = controller.delete(id);
        if(canDelete){
            System.out.println("Xoá thành công!");
        } else {
            System.out.println("Xoá thất bại");
        }
    }

    //Tìm kiếm sinh viên theo chuyên ngành
    public void findByMajor() {
        System.out.println("===== TÌM SINH VIÊN THEO CHUYÊN NGÀNH =====");
        System.out.print("Nhập tên chuyên ngành: ");

        String majorName = sc.nextLine().trim();

        List<Student> students = controller.findByMajor(majorName);

        if (students.isEmpty()) {
            System.out.println("Không tìm thấy sinh viên thuộc chuyên ngành này!");
            return;
        }
        System.out.println("+-----+-------------------------+-----------------------------------+---------------+--------------------+");
        System.out.printf("|%5s|%25s|%35s|%15s|%20s|\n", "ID", "FullName", "Email", "Date Of Birth", "Major Name");
        System.out.println("+-----+-------------------------+-----------------------------------+---------------+--------------------+");
        for(Student stu : students){
            System.out.printf("|%5s|%25s|%35s|%15s|%20s|\n", stu.getId(), stu.getFullName(), stu.getEmail(), stu.getDate(), Objects.nonNull(stu.getMajor()) ? stu.getMajor().getMajorName() : "");
        }
        System.out.println("+-----+-------------------------+-----------------------------------+---------------+--------------------+");
    }

    //Kiểm tra password
    public void checkPassword(){
        System.out.println("===== CHỨC NĂNG KIỂM TRA PASSWORD =====");
        while (true){
            System.out.println("Nhập password: ");
            String password = sc.nextLine();
            boolean check = controller.checkPassword(password);
            if (check) {
                System.out.println("Password hợp lệ!");
                break;
            } else {
                System.err.println("Password không hợp lệ! Vui lòng nhập lại!");
            }
        }


    }

    public void menu(){
        while (true){
            System.out.println("+----------------------------------------+");
            System.out.printf("|%40s|\n", "MỜI BẠN CHỌN CHỨC NĂNG            ");
            System.out.println("+----------------------------------------+");
            System.out.printf("|%40s|\n", " 1. Xem danh sách thông tin sinh viên   ");
            System.out.printf("|%40s|\n", " 2. Thêm sinh viên mới                  ");
            System.out.printf("|%40s|\n", " 3. Cập nhật chuyên ngành cho sinh viên ");
            System.out.printf("|%40s|\n", " 4. Xoá sinh viên theo ID               ");
            System.out.printf("|%40s|\n", " 5. Tìm kiếm sinh viên theo chuyên ngành");
            System.out.printf("|%40s|\n", " 6. Tìm kiếm giảng viên theo ID         ");
            System.out.printf("|%40s|\n", " 7. Chức năng kiểm tra Password         ");
            System.out.printf("|%40s|\n", " 8. Exit                                ");
            System.out.println("+----------------------------------------+");
            String choice = sc.nextLine();
            switch (choice){
                case "1" :
                    this.findAll();
                    break;
                case "2" :
                    this.create();
                    break;
                case "3" :
                    this.update();
                    break;
                case "4" :
                    this.delete();
                    break;
                case "5" :
                    this.findByMajor();
                    break;
                case "6" :
                    break;
                case "7" :
                    this.checkPassword();
                    break;
                case "8" :
                    System.exit(0);
                default:
                    System.err.println("Nhập lỗi - Yêu cầu nhập lại!");
            }
        }
    }


}
