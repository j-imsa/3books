package ch03;

public class BinarySearch {
    public static int search(int[] a, int key) {
        return search(a, key, 0, a.length - 1);
    }

    private static int search(int[] a, int key, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (key < a[mid]) {
            return search(a, key, low, mid - 1);
        }
        if (key > a[mid]) {
            return search(a, key, mid + 1, high);
        }
        return mid;
    }
}
