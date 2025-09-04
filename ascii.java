import java.util.Scanner;

public class ascii {
    public static void main(String[] args) {
        Scanner Sarathi=new Scanner(System.in);
        char character=Sarathi.next().charAt(1);
        int ASCIIvalue=character;
        System.out.println(character+":"+ASCIIvalue);
        Sarathi.close();
    }
}
