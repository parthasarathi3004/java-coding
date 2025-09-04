import java.util.*;
public class floatval{
    public static void main(String[] args) {
        Scanner sarathi=new Scanner(System.in);
        float floatvalue=sarathi.nextFloat();
        int precision=sarathi.nextInt();
        System.out.printf("%." + precision + "f",floatvalue);
        sarathi.close();
    }
}