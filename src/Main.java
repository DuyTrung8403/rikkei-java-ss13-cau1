import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManager users = new UserManager();
        do {
            System.out.println("\n--- Quản Lý Người Dùng ---");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng theo email");
            System.out.println("3. Hiển thị danh sách");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.println("Nhập email:");
                    String email = sc.nextLine();
                    System.out.println("Nhập số điện thoại");
                    String phone = sc.nextLine();

                    users.addUser(new Person(name, email, phone));
                    break;
                case 2:
                    System.out.println("Nhập email của người dùng bạn muốn xóa: ");
                    String removeEmail = sc.nextLine();
                    users.removeUserByEmail(removeEmail);
                    break;
                case 3:
                    users.displayUsers();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Sai cú pháp vui lòng nhập lại");
            }
        } while (true);


    }
}