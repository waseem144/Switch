import java.util.Scanner;

public class ReadGender {
    private String gender;

    public ReadGender() {
    }

    public ReadGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the gender M/F:" );
        setGender(scanner.next());

    }
    public  void resultReadGender(){
        switch (getGender()){
            case "M":
            case "m":
                System.out.println("You entered male");
                break;
            case "F":
            case "f":
                System.out.println("You entered female");
                break;
            default:
                System.out.println("Invalid gender");

        }
    }
}
