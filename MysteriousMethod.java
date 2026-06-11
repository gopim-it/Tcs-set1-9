class MysteriousMethod {
    static int digitSum(int n){
        int sum=0;
        while(n>0){
            sum += n%10;
            n/=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int N = 99, R = 3;

        if(R==0){
            System.out.println(0);
            return;
        }

        int total = digitSum(N) * R;

        while(total >= 10)
            total = digitSum(total);

        System.out.println(total);
    }
}
