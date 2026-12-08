public class largestdigit1 {
    public static void main(String[] args) {
        int n = 5832;
        int temp = n;
        int[] arr = new int[4];
        int i = 0;
        int largest = 0;

        while (temp > 0) {
            arr[i] = temp % 10;
            temp = temp / 10;
            i++;
        }

        for (int j = 0; j < i; j++) {
            if (arr[j] > largest) {
                largest = arr[j];
            }
        }

        System.out.println("Largest digit: " + largest);
    }
}