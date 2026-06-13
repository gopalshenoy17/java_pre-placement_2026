
class Payment{
 void pay()
 {
 System.out.println("payment processing");
 }
}
class Upi extends Payment{
 void pay()
 {
 System.out.println("payment usnig upi");
 }
}
class Card extends Payment{
 void pay()
 {
 System.out.println("payment using cared");
 }
}
public class a5payment{
 public static void main(String[] args) {
 Payment p;
 p=new Upi();
 p.pay();
 p=new Card();
 p.pay();
 }
}