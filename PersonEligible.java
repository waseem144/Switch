import java.util.Scanner;

public class PersonEligible {
    private int age;

    public PersonEligible() {
    }

    public PersonEligible(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the age:" );
        setAge(scanner.nextInt());

    }
    public void resultPersonEligible(){
        switch (getAge()){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                System.out.println("You are not eligible");
                break;
            default:
                System.out.println("Yuo are eligible");

        }
    }
}
