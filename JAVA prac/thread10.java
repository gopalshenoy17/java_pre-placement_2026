public class thread10 {
 public static void main(String[] args) {
 Thread t=Thread.currentThread();
 System.out.println(t.getName());
 System.out.println(t.getPriority());
 t.setPriority(9);
 System.out.println(t.getPriority());
 }
}