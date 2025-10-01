import java.util.Scanner;

public class ColorMapping {
    private  char colour;

    public ColorMapping() {
    }

    public ColorMapping(char colour) {
        this.colour = colour;
    }

    public int getColour() {
        return colour;
    }

    public void setColour(char colour) {
        this.colour = colour;
    }
    public  void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the color:" );
        setColour(scanner.next().charAt(0));

    }
    public String resultColorMapping(){
        return  switch (getColour()){
            case 'V' -> "Violet";
            case 'I' -> "Indigo";
            case 'B' -> "Blue";
            case 'G' -> "Green";
            case 'Y' -> "Yellow";
            case 'O' -> "Orange";
            case 'R' -> "Red";
            default -> "Invalid color";
        };
    }
}
