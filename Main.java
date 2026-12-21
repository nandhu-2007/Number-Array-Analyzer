import java.util.*;
public class Main {
    // Method to calculate sum
    static int sum(int a[]) {
        int s = 0;
        for (int i = 0; i < a.length; i++) {
            s = s + a[i];
        }
        return s;
    }
    // Method to calculate average
    static double average(int a[]) {
        return (double) sum(a) / a.length;
    }

    // Method to find largest number
    static int largest(int a[]) {
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

    // Method to find smallest number
    static int smallest(int a[]) {
        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        return min;
    }

    // Method to sort numbers
    static void sort(int a[]) {
        Arrays.sort(a);
    }

    // Main method
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid array size.");
        }
        else if (n == 0) {
            System.out.println("Array is empty.");
        }
        else {
            int a[] = new int[n];
            // Read array elements
            System.out.println("Enter array elements:");
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            // Display results
            System.out.println("\nCalculation Results");
            System.out.println("--------------------------------");
            System.out.printf("%-15s %10d%n", "Sum", sum(a));
            System.out.printf("%-15s %10.2f%n", "Average", average(a));
            System.out.printf("%-15s %10d%n", "Largest", largest(a));
            System.out.printf("%-15s %10d%n", "Smallest", smallest(a));
            
            // Sort and display array
            sort(a);
            System.out.print("Sorted Array: ");
            for (int i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }
        }

        sc.close();
    }
}
