class Vehicle{
 int price=20000;
 public void disp()
 {
 System.out.println("price="+price);
 }
}
class Car extends Vehicle{
 int price=40000;
 void show()
 {
 System.out.println("price in the car class="+super.price);
 super.disp();
 }
}
public class a2vehicle {
 public static void main(String[] args) {
 Car c=new Car();
 c.show();
 }
}
