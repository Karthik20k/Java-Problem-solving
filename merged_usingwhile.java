
public class merged_usingwhile {
   
    public static void mergeArrays(int a[], int b[]) {
        int n = a.length;
        int m = b.length;
        int c[] = new int[n + m];

        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }
            k++;
        }

        while (i < n) {
            c[k] = a[i];
            i++;
            k++;
        }

        while (j < m) {
            c[k] = b[j];
            j++;
            k++;
        }

        System.out.println("Merged Array:");
        for (int x : c) {
            System.out.print(x + " ");
        }
    }

    public static void main(String[] args) {
        int a[] = {1, 3, 5, 7,10};
        int b[] = {2, 4, 6, 8,9};

        mergeArrays(a, b);
    }
}

