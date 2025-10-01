import java.util.Scanner;

public class ConfirmDepartment {
    private  String id;

    public ConfirmDepartment() {
    }

    public ConfirmDepartment(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the id:" );
        setId(scanner.next());

    }
    public void displayConfirmDepartment(){
        switch (getId()) {
            case "CS_1":
                System.out.println("The department of student is computer science ");
                break;
            case "SE_2":
                System.out.println("The department of student is software engineering");
                break;
            case "IT_3":
                System.out.println("The department of student is information technology");
                break;
            case "AI_4":
                System.out.println("The department of student is Artificial intelligence");
                break;
            default:
                System.out.println("Anonymous Department");

        }
    }
}
