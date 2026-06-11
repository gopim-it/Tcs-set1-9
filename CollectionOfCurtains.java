class CollectionOfCurtains {
    public static void main(String[] args) {
        String s = "bbbaaababa";
        int L = 3, max = 0;

        for(int i=0;i<s.length();i+=L){
            int count = 0;
            String part = s.substring(i, Math.min(i+L, s.length()));

            for(char ch : part.toCharArray())
                if(ch=='a') count++;

            max = Math.max(max, count);
        }
        System.out.println(max);
    }
}
