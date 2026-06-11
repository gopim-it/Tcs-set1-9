class TogglingBits {
    public static void main(String[] args) {
        int n = 10;
        int bits = Integer.toBinaryString(n).length();
        int mask = (1 << bits) - 1;
        System.out.println(n ^ mask);
    }
}