import java.util.Scanner;

public class CheckCharractor {
    private char value;

    public CheckCharractor() {

    }

    public CheckCharractor(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public void setValue(char value) {
        this.value = value;
    }
    public void input(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value:" );
        setValue(scanner.next().charAt(0));

    }
    public void  resultCheckCharacter(){
        char ch = getValue();
        switch (Character.getType(ch)){
        case Character.UPPERCASE_LETTER:
        case Character.LOWERCASE_LETTER:
        System.out.println( ch+ " is an alphabet");
        break;
            case Character.DECIMAL_DIGIT_NUMBER:
                System.out.println(ch+ " is a integer ");
                break;
            default:
                System.out.println(ch+ " is a special symbol");


    }
    }
}
