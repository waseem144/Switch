import java.util.Scanner;

public class UserDetail {
    private int id;

    public UserDetail() {
    }

    public UserDetail(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void input (){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the id:" );
        setId(scanner.nextInt());

    }
    public void resultUserDetail(){
        switch (getId()){
            case 1369:
                System.out.println( "name of the user: " + "Muhammad waseem");
                System.out.println("age of the user: " + "19");
                System.out.println("His Carrier :" + "Study in university");
                System.out.println("He is innocent");
                break;
            default:
                System.out.println("You have no about");
        }
    }
}
