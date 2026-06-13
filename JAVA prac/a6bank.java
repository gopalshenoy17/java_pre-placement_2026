abstract class bank{
 abstract double intrest();
}
class sbi extends bank{
 double intrest(){
 return 5.6;
 }
}
class cbi extends bank{
 double intrest()
 {
 return 6.7;
 }
}
public class a6bank {
 public static void main(String[] args) {
 bank b;
 b=new sbi();
 System.out.println("sbi interest="+b.intrest());
 b=new cbi();
 System.out.println("cbi interest="+b.intrest());
 }
}