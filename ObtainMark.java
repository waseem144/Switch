import java.util.Scanner;

public class ObtainMark {
    private  char grade;

    public ObtainMark() {
    }

    public ObtainMark(char grade) {
        this.grade = grade;
    }

    public char getGrade() {
        return grade;
    }
    public void setGrade(char grade) {
        this.grade = grade;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the grade:");
        setGrade(scanner.next().charAt(0));

    }
    public void resultObtainMark(){
        switch (getGrade()){
            case 'A':
            case 'a':
                System.out.println("Your marks is 90 or 90 plus");
                break;
            case 'B':
            case 'b':
                System.out.println("Your marks is 80 or 80 plus");
                break;
            case 'C':
            case 'c':
                System.out.println("Your marks is 70 or 70 plus");
                break;
            case 'D':
            case'd':
                System.out.println("Your marks is 60 or 60 plus");
                break;
            default:
                System.out.println("Your are fail");
        }
    }

}
