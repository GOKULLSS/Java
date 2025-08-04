import java.util.Scanner;

class QuickSort {

    public static void quickSort(String[] A, int p, int q) {
        if (p < q) {
            int r = partition(A, p, q);
            quickSort(A, p, r - 1);
            quickSort(A, r + 1, q);
        }
    }

    public static int partition(String[] A, int p, int q) {
        String pivot = A[q];
        int i = p - 1;

        for (int j = p; j < q; j++) {
            if (A[j].compareTo(pivot) <= 0) {
                i++;
                String temp = A[i];
                A[i] = A[j];
                A[j] = temp;
            }
        }

        String temp = A[i + 1];
        A[i + 1] = A[q];
        A[q] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] A = new String[n];

        System.out.println("Enter the String in the array:");
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextLine();
        }

        if (A != null && A.length > 1) {
            quickSort(A, 0, n - 1);

            System.out.println("Sorted array:");
            for (int i = 0; i < n; i++) {
                System.out.print(A[i] + " ");
            }
        } else {
            System.out.println("Array is empty or has only one element.");
        }
    }
}
