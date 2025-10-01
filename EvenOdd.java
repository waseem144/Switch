import java.util.Scanner;

public class EvenOdd {
    private int num1;

    public EvenOdd() {
    }

    public EvenOdd(int num1) {
        this.num1 = num1;

    }

    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }


    public  void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number:" );
        setNum1(scanner.nextInt());


    }
    public String resultEvenOdd(){
        return  switch (getNum1()%2==0?1:0){
            case 1 -> "Number is even";
            default -> "Number is odd";
        };
    }
}
