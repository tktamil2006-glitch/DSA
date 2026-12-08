public class count {
    public static void main(String[] args) {
        int arr[] = {10, 45, 23, 67, 34};
        int even=0,odd=0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] % 2==0) {
                even++;
            }
            else 
                odd++;
        }

        System.out.println("even: " + even);
        System.err.println("odd:"+odd);
    }
}

