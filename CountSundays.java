class CountSundays {
    public static void main(String[] args) {
        String start = "mon";
        int days = 13;

        String[] week = {"sun","mon","tue","wed","thu","fri","sat"};
        int pos = 0;
        for(int i=0;i<7;i++)
            if(week[i].equals(start)) pos = i;

        int count = 0;
        for(int d=1; d<=days; d++)
            if((pos + d - 1) % 7 == 0) count++;

        System.out.println(count);
    }
}
