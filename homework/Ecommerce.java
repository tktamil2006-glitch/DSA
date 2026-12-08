import java.util.HashSet;

public class Ecommerce {
   public static void main(String[] args) {
        int[] arr = {101, 205, 101, 310, 205};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> dup = new HashSet<>();

        for (int n : arr) {
            if (!seen.add(n)) {
                dup.add(n);
            }
        }

        System.out.println(dup.isEmpty() ? "No duplicates found" : dup);
    }
}
