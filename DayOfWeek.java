import java.util.Scanner;

public class DayOfWeek {
    private int days;

    public DayOfWeek() {
    }

    public DayOfWeek(int days)
    {
        this.days = days;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number:" );

        setDays(scanner.nextInt());
    }
    public String resultDaysOfWeek(){
        return switch (getDays()){
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";

        };
    }
}
