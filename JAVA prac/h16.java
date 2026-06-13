class h16{
    public static void main(String[] args) {
        int a=1,b=2,c=3,temp;
        int space;
        space=4-1;
        System.out.println("    "+a);
        for(int i=2;i<=4;i++){
            for(int j=1;j<=i;j++){
                 for(int k=1;k<=4-i;k++){
                
            System.out.print(" ");
            }
                System.out.print(a+" ");
                c=a+b;
                temp=a;
                a=b;
                b=c;
                
                
                
                }
                System.out.println();
            }
        }
    }

