public class h8 {
    public static void main (String [] args){
        int t1=1,t2=4,t3=7,n=10;
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        while(t1<=n){
            int temp=t1;
            t1=t2;
            t2=t3;
            t3=temp+t1+t2;
                System.out.println(t3+" ");
        }
    }
}