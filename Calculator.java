import java.util.Scanner;

public class Calculator {
    private  int a;
    private int b;
    private  char operator;

    public Calculator() {
    }

    public Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public Calculator(int a, int b, char operator) {
        this.a = a;
        this.b = b;
        this.operator = operator;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public char getOperator() {
        return operator;
    }

    public void setOperator(char operator) {
        this.operator = operator;
    }
    public  void input (){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of a:" );
        setA(scanner.nextInt());
        System.out.print("Enter the operator:" );
        setOperator(scanner.next().charAt(0));
        System.out.print("Enter the value of b:" );
        setB(scanner.nextInt());
    }

    public int  resultCalculator(){
       return switch (getOperator()){
            case '+' -> getA()+getB();
            case '-' -> getA()-getB();
            case '/' -> getA()/getB();
            case '%' -> getA()%getB();
            case '*' -> getA()*getB();
           default -> '0';
        };
    }
}
