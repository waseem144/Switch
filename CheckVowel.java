import java.util.Scanner;

public class CheckVowel {
    private char alphabet;

    public CheckVowel() {
    }

    public CheckVowel(char alphabet) {

        this.alphabet = alphabet;
    }

    public char getAlphabet() {

        return alphabet;
    }

    public void setAlphabet(char alphabet) {

        this.alphabet = alphabet;
    }
    public void input(){
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter the alphabet:" );
        setAlphabet(scanner.next().charAt(0));

    }
    public void resultVowel(){
        switch (getAlphabet()){
            case 'A':
            case 'a':
            case 'E':
            case 'e':
            case 'I':
            case 'i':
            case 'O':
            case 'o':
            case 'U':
            case 'u':
                System.out.println("The Alphabet is vowel");
                break;
            default:
                System.out.println("The alphabet is consonant");
        };

    }
}
