import java.util.Iterator;
import java.util.LinkedList;
public class UserManager {
    //Khởi tạo LinkedList để chứa đối tượng Person
    private LinkedList<Person> userList;

    public UserManager() {
        this.userList = new LinkedList<>();
    }

    public void addUser(Person person) {
        this.userList.add(person);
        System.out.println("Thêm thành công");
    }

    public void removeUserByEmail(String email) {
        boolean found = false;
        Iterator<Person> p = this.userList.iterator();
        //Tiếp tục duyệt nếu vẫn còn phần tử kế tiếp
        while (p.hasNext()) {
            // Di chuyển con trỏ lên 1 bước và trả về phần tử vị trí hiện tại
            Person person = p.next();
            if (person.getEmail().equals(email)) {
                found = true;
                p.remove();
                System.out.println("Đã xóa người dùng có email" + email);
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy email" + email);
        }
    }

    public void displayUsers() {
        if(this.userList.isEmpty()) {
            System.out.println("Danh sách người dùng trống");
            return;
        }
        System.out.println("===Danh sách người dùng===");
        for(Person p: this.userList) {
            System.out.println(p.toString());
            System.out.println("--------------------------");
        }
    }

}
