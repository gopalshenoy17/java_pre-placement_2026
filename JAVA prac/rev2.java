import java.util.Scanner;
class rev2{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string:");
        String str=sc.nextLine();
        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        System.out.println("Reversed string is: " + sb);
        sc.close();
    }
}