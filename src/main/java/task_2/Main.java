package task_2;

public class Main {
    public static void main(String[] args) {

        Admin admin = new Admin();
        admin.username = "AdminAna";
        admin.email = "adminana@gmail.com";

        admin.displayUserInfo();

        admin.deleteUser("Admin");
        admin.deleteUser("");
    }
}