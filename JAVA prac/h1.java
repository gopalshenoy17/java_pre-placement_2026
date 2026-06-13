import java.util.Scanner;
class h1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var d = false;
        var b = 10;
        var c = 15;
        var a = 5;

        System.out.println((a > b) && (a > c) ? "a is greater" : (b > a && b > c) ? "b is greater" : "c is greater");
        System.out.println((b < a) ? "a" : "b");

        if (d == false) {
            System.out.println("d is false");
        } else {
            System.out.println("d is true");
        }

        System.out.print("Enter driver age: ");
        int age = sc.nextInt();

        while (age < 18 || age > 60) {
            if (age < 18) {
                System.out.println("cannot drive");
            } else {
                System.out.println("renew licence");
            }
            System.out.print("Enter driver age again: ");
            age = sc.nextInt();
        }

        System.out.println("permit");
        sc.close();
    }
}

