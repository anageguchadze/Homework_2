package task_1;

public class Main {
    public static void main(String[] args) {

        User user1 = new User();
        user1.setUsername("AdminAna");
        user1.setPassword("Adminana12345");
        user1.setAge(25);
        user1.validateUser();

        User user2 = new User();
        user2.setUsername("");
        user2.setPassword("123");
        user2.setAge(16);
        user2.validateUser();
    }
}