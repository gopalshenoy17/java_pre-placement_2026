class h9{
    public static void main(String args[]){
        int i,j;
        int n=5;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.println((char)('A'+j));
            }
            int space=2*(n-i);
            for(j=1;j<=space;j++){
                System.out.print(" ");
            }
            for(j=i-1;j>=0;j--){
                System.out.print((char)('A'+j));
            }
            System.out.println();
}   
        
    }
}