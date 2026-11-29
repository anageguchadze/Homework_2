package task_3;

public class Main {
    public static void main(String[] args) {

        Admin admin = new Admin();
        admin.username = "AdminAna";
        System.out.println("Username: " + admin.username);

        admin.displayRole();
        admin.checkAccess();
    }
}