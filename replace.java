import java.util.*;
public class replace {
    public static void main(String[] args) {
        Scanner Sarath=new Scanner(System.in);
        String input=Sarath.next();
        System.out.println(input.replaceAll("0*$", "").replaceAll ("\\.$",""));
        Sarath.close();
    }
}
