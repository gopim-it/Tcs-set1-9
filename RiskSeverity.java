class RiskSeverity {
    public static void main(String[] args) {
        int[] arr = {1,0,2,0,1,0,2};
        int c0=0,c1=0,c2=0;

        for(int n:arr){
            if(n==0) c0++;
            else if(n==1) c1++;
            else c2++;
        }

        while(c0-->0) System.out.print("0 ");
        while(c1-->0) System.out.print("1 ");
        while(c2-->0) System.out.print("2 ");
    }
}