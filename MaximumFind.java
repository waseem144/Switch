import java.util.Scanner;

public class MaximumFind {
    private int num1;
    private  int num2;
    private  int num3;

    public MaximumFind() {
    }

    public MaximumFind(int num1, int num2, int num3) {
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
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

    public int getNum3() {
        return num3;
    }

    public void setNum3(int num3) {
        this.num3 = num3;
    }
    public  void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the 1st number:" );
        setNum1(scanner.nextInt());
        System.out.println("Enter the 2nd number:" );
        setNum2(scanner.nextInt());
        System.out.println("Enter the 3rd number:" );
        setNum3(scanner.nextInt());

    }
    public void resultMaximumFind(){
        int max = (getNum1()>getNum2())?getNum1():getNum2();
        max = (max>getNum3())? max : getNum3();

        switch (max){
            default -> System.out.println("The maximum number is " + max);
        }

    }
}