class ChocolateFactory {
    public static void main(String[] args) {
        int[] arr = {4,5,0,1,9,0,5,0};
        int[] result = new int[arr.length];
        int index = 0;

        for (int num : arr)
            if (num != 0) result[index++] = num;

        while (index < arr.length)
            result[index++] = 0;

        for (int n : result)
            System.out.print(n + " ");
    }
}
