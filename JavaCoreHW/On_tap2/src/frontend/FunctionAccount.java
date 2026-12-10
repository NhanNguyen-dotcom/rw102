package frontend;

import backend.controller.AccountController;
import backend.controller.DepartmentController;
import backend.controller.PositionController;
import entity.Account;
import entity.Department;
import entity.Position;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class FunctionAccount {
    Scanner sc = new Scanner(System.in);
    private AccountController accountController;
    private DepartmentController departmentController;
    private PositionController positionController;
    public FunctionAccount(){
        accountController = new AccountController();
        departmentController = new DepartmentController();
        positionController = new PositionController();
    }

    public void menu(){
        while (true){
            System.out.println("===== MỜI BẠN CHỌN CHỨC NĂNG =====");
            System.out.println("1. Hiển thị toàn bộ account.");
            System.out.println("2. Thêm mới account.");
            System.out.println("3. Xoá account theo id.");
            System.out.println("4. Update account theo id.");
            System.out.println("5. Thoát");
            String choice = sc.nextLine();
            switch (choice){
                case "1" :
                    this.findAll();
                    break;
                case "2" :
                    this.create();
                    break;
                case "3" :
                    this.delete();
                    break;
                case "4" :
                    this.update();
                    break;
                case "5" :
                    System.exit(0);
                default:
                    System.out.println("Vui lòng chọn lại!");
            }
        }
    }

    private void update() {
        System.out.println("===== UPDATE ACCOUNT =====");
        System.out.println("Mời bạn nhập ID account muốn update thông tin: ");
        int id = 0;
        while (true){
            if(sc.hasNextInt()){
                id = sc.nextInt();
                sc.nextLine();
                if(id <= 0){
                    System.err.println("Vui lòng nhập lại!");
                } else {
                    if(!accountController.checkIdExists(id)){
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

        String username;
        while (true){
            System.out.println("Nhập username: ");
            username = sc.nextLine();
            if(username.trim().length() < 5 || username.trim().length() > 50){
                System.err.println("Nhập username dài từ 5-50 kí tự");
                continue;
            }
            if(accountController.checkUsernameExists(username, id)){
                System.out.println("Username đã tồn tại!");
                continue;
            }
            break;
        }
        boolean check = accountController.update(id, username);
        if(check){
            System.out.println("Update thành công!");
        } else {
            System.out.println("Update thất bại");
        }

    }

    private void delete() {
        System.out.println("===== XOÁ ACCOUNT =====");
        // nhập id cần xoá
        System.out.println("Mời bạn nhập id cần xoá");
        int id = 0;
        while (true){
            if(sc.hasNextInt()){
                id = sc.nextInt();
                sc.nextLine();
                if(id <= 0){
                    System.err.println("Vui lòng nhập lại!");
                } else {
                    if(!accountController.checkIdExists(id)){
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
        boolean canDelete = accountController.delete(id);
        if(canDelete){
            System.out.println("Xoá thành công!");
        } else {
            System.out.println("Xoá thất bại");
        }

        // gọi đến controller để xoá
    }

    private void create() {
        System.out.println("===== CHỨC NĂNG TẠO MỚI ACCOUNT =====");
        Account account = new Account();
        while (true){
            System.out.println("Nhập username: ");
            String username = sc.nextLine();
            if(username.trim().length() < 5 || username.trim().length() > 50){
                System.err.println("Nhập username dài từ 5-50 kí tự");
                continue;
            }
            if(accountController.checkUsernameExists(username, null)){
                System.out.println("Username đã tồn tại!");
                continue;
            }
            account.setUsername(username);
            break;
        }
        while (true){
            System.out.println("Nhập fullname: ");
            String fullName = sc.nextLine();
            if(fullName.trim().length() < 5 || fullName.trim().length() > 50){
                System.err.println("Nhập username dài từ 5-50 kí tự");
                continue;
            }
            account.setFullName(fullName);
            break;
        }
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
            if(accountController.checkEmailExists(email, null)){
                System.err.println("Email đã tồn tại!");
                continue;
            }
            account.setEmail(email);
            break;
        }


        while (true){
            Department department = null;
            List<Department> departments = departmentController.findAll();
            System.out.println("Chọn ID phòng ban muốn thêm vào: ");
            for(Department dep : departments){
                System.out.printf("ID: %s - Name: %s\n", dep.getId(), dep.getName());
            }
            if(sc.hasNextInt()){
                int depId = sc.nextInt();
                sc.nextLine();

                for(Department dep : departments){
                    if(dep.getId() == depId){
                        department = dep;
                        break;
                    }
                }
                if(Objects.isNull(department)){
                    System.out.println("DepartmentID không tồn tại. Nhập lại: ");
                } else {
                    account.setDepartment(department);
                    break;
                }
            } else {
                System.out.println("Chọn sai. Chọn lại phòng ban!");
                sc.nextLine();
            }

        }

        while (true){
            Position position = null;
            List<Position> positions = positionController.findAll();
            System.out.println("Chọn ID chức vụ muốn thêm vào: ");
            for(Position pos : positions){
                System.out.printf("ID: %s - Name: %s\n", pos.getId(), pos.getName());
            }
            if(sc.hasNextInt()){
                int posId = sc.nextInt();
                sc.nextLine();

                for(Position pos : positions){
                    if(pos.getId() == posId){
                        position = pos;
                        break;
                    }
                }
                if(Objects.isNull(position)){
                    System.out.println("PositionID không tồn tại. Nhập lại: ");
                } else {
                    account.setPosition(position);
                    break;
                }
            } else {
                System.out.println("Chọn sai. Chọn lại phòng ban!");
                sc.nextLine();
            }

        }
        boolean check = accountController.create(account);
        if(check){
            System.out.println("Thêm thành công!");
        } else {
            System.out.println("Thêm thất bại");
        }
    }

    private void findAll() {
        System.out.println("===== HIỂN THỊ TOÀN BỘ ACCOUNT =====");
        List<Account> accounts = accountController.findAll();
        System.out.println("+-----+-------------------------+-------------------------+-------------------------+-------------------------+-------------------------+");
        System.out.printf("|%5s|%25s|%25s|%25s|%25s|%25s|\n", "ID", "Username", "FullName", "Email", "Department", "Position");
        System.out.println("+-----+-------------------------+-------------------------+-------------------------+-------------------------+-------------------------+");
        for(Account acc : accounts){
            System.out.printf("|%5s|%25s|%25s|%25s|%25s|%25s|\n", acc.getId(), acc.getUsername(), acc.getFullName(), acc.getEmail(), Objects.nonNull(acc.getDepartment()) ? acc.getDepartment().getName() : "", Objects.nonNull(acc.getPosition()) ? acc.getPosition().getName() : "");
        }
        System.out.println("+-----+-------------------------+-------------------------+-------------------------+-------------------------+-------------------------+");
    }
}
