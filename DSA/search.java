public class search {
    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5};
        int key = 5;
        int found = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = i;
                break;
            }
        }
        if (found >= 0) {
            System.out.println("Element found at index: " + found);
        } else {
            System.out.println("Element not found");
        }
    }
}
    
