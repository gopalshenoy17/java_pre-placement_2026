class calc extends Thread{
 int result=0;
 int n;
 calc(int n)
 {
 this.n=n;
 }
 public void run()
 {
 for(int i=0;i<n;i++)
 {
 result+=i;
 }
 System.out.println("Sum up to " + n + " = " + result);
 }
}
public class b11printing {
 public static void main(String[] args) {
 calc c1=new calc(5);
 calc c2=new calc(7);
 c1.run();
 c2.run();
 try{
 c1.join();
 c2.join();
 }
 catch(InterruptedException e){
 System.out.println(e);
 }
 System.out.println("all the thread finisied exection");
 }
}