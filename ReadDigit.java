import java.util.Scanner;

public class ReadDigit {
    private int digit;

    public ReadDigit() {
    }

    public ReadDigit(int digit) {
        this.digit = digit;
    }

    public int getDigit() {
        return digit;
    }

    public void setDigit(int digit) {
        this.digit = digit;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the digit:" );
        setDigit(scanner.nextInt());

    }
    public String resultReadDigit(){
        return switch (getDigit()){
            case 1 -> "one";
            case 2 -> "two";
            case 3 -> "Three";
            case 4 -> "Four";
            case 5 -> "Five";
            case 6 -> "Six";
            case 7 -> "Seven";
            case 8 -> "Eight";
            case 9 -> "Nine";
            case 10 -> "Ten";
            case 11 -> "Eleven";
            case 12 -> "Twelve";
            case 13 -> "Thirteen";
            case 14 -> "Fourteen";
            case 15 -> "Fifteen";
            case 16 -> "Sixteen";
            case 17 -> "Seventeen";
            case 18 -> "Eighteen";
            case 19 -> "Nineteen";
            case 20 -> "Twenty";
            default -> "Wrong digit";




        };
    }
}
