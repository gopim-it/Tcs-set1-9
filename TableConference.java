class TableConference {
    static long fact(long n){
        long f=1;
        for(long i=2;i<=n;i++) f*=i;
        return f;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(2 * fact(n-2));
    }
}