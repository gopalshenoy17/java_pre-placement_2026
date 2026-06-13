import java.util.Scanner;

public class h7 {
    public static void main (String [] args){
         int i;
        int n = 50;

        for (i = 1; i <= n; i++) {
            if (i % 4 != 0) {
                System.out.println(i * i);
            }
        }
    }
}
