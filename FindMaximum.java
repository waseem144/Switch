import java.util.Scanner;

public class FindMaximum {
    private  int num1;
     private int num2;

    public FindMaximum() {
    }

    public FindMaximum(int num1) {
        this.num1 = num1;
    }

    public FindMaximum(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number 1:" );
        setNum1(scanner.nextInt());
        System.out.print("Enter the number 2:" );
        setNum2(scanner.nextInt());
        System.out.print("The maximum number is");
    }
    public int  resultFindMaximum(){
       return switch (getNum1()>getNum2()?1:getNum2()>getNum1()?2:0){
           case 1 -> getNum1();
           case 2 -> getNum2();
           default -> 0;
       };
    }

}
