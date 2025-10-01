import java.util.Scanner;

public class DaysInMonth {
    private int month;

    public DaysInMonth() {
    }

    public DaysInMonth(int month) {
        this.month = month;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the month number:");
        setMonth(scanner.nextInt());

    }

    public void resultDaysInMonth() {
        switch (getMonth()) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("The number of days are 31");
                break;
            case 2:
                System.out.println("The number of days are 28 or 29");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("The number of days are 30");
                break;

        };
    }
}