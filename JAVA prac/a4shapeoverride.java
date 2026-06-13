class Shape{
 void area()
 {
 System.out.println("shape is not defined");
 }
}
class Circle extends Shape{
 int radius;
 Circle(int radius)
 {
 this.radius=radius;
 }
 void area()
 {
 double area=3.14*radius*radius;
 System.out.println("circle area="+area);
 }
}
class Rectangle extends Shape{
 int length,width;
 Rectangle(int length,int width){
 this.length =length;
 this.width=width;
 }
 void area()
 {
 double area=length*width;
 System.out.println("rectangle area="+area);
 }
}
public class a4shapeoverride {
 public static void main(String[] args) {
 Circle c=new Circle(5);
 Rectangle r=new Rectangle(3,4);
 c.area();
 r.area();
 }
}
