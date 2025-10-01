import java.util.Scanner;

public class NumberCharacter {
    private   char number;

    public NumberCharacter() {
    }

    public NumberCharacter(char number) {
        this.number = number;
    }

    public char getNumber() {
        return number;
    }

    public void setNumber(char number) {
        this.number = number;
    }
   public void input(){
       Scanner scanner = new Scanner(System.in);
       System.out.print("Enter the number:" );
       setNumber(scanner.next().charAt(0));


   }
   public void resultCHechCharacter(){
        switch (getNumber()){
            case '1':
                System.out.println('O');
            case '2':
                System.out.println('T');
            case '3':
                System.out.println('T');
            case '4':
                System.out.println('F');
            case '5':
                System.out.println("F");
            case '6':
                System.out.println('S');
            case '7':
                System.out.println('S');
            case '8':
                System.out.println('E');
            case '9':
                System.out.println('N');
            default:
                System.out.println('T');

        }
   }
}
