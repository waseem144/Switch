import java.util.Scanner;

public class CheckNumber {
    private int number;

    public CheckNumber() {
    }

    public CheckNumber(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number:" );
        setNumber(scanner.nextInt());

    }
    public String resultCheckNumber(){
        return  switch (getNumber()>0?1:getNumber()<0?2:0){
            case 1 -> "The number is positive";
            case 2 -> "The number is negative";
            default -> "The number is zero";

        };
    }
}
