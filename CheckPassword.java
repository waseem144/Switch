import java.util.Scanner;

public class CheckPassword {
    private String password;


    public CheckPassword() {
    }

    public CheckPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the password:");
        setPassword(scanner.next());

    }

    public void resultCheckPassword() {

        switch (getPassword()) {
            case "waseem12340":
                System.out.println( getPassword()+" The password is correct");
                break;
            default:
                System.out.println("The password is incorrect");


        }
    }
}