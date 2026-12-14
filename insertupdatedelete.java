public class insertupdatedelete {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 0};
        int n = 4, pos = 2, value = 25;
        // Insertion
        for (int i = n; i >= pos; i--)
            a[i] = a[i-1];
        a[pos-1] = value;
        n++;
        System.out.println(a[1]);
        // Update
        a[1] = 50;
        // Deletion
        for (int i = 1; i < n-1; i++)
            a[i] = a[i+1];
        n--;
        // Search
        int key = 30;
        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                System.out.println("Found");
                break;
            }
        }
        // Display
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");
    }
}


