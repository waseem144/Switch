import java.util.Scanner;

public class FindLastDigit {
    private long number;

    public FindLastDigit() {
    }

    public FindLastDigit(long number) {
        this.number = number;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }
    public  void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: " );
        setNumber(scanner.nextInt());


    }
    public int lastDigit(){
        return  (int) getNumber()%10;

    }
    public long resultFindLastDigit(){
       return switch (lastDigit()){
            case 1 -> getNumber()/10;
            case 5 -> getNumber()/100;
            case 9 -> getNumber()/1000;
           default -> getNumber()/20;
        };
    }
}
