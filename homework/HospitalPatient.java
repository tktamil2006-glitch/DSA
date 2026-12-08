public class HospitalPatient {
    public static void main(String[] args) {
        int[] ids = {101, 205, 310, 415, 520};
        int target = 315;

        int low = 0;
        int high = ids.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (ids[mid] == target) {
                System.out.println("Patient ID exists");
                System.out.println("Index: " + mid);
                return;
            } else if (ids[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Patient ID does not exist");
    }
}
