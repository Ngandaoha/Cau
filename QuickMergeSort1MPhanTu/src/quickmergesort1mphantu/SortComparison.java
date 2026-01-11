package quickmergesort1mphantu;

import java.util.Random;

public class SortComparison {

    /* ================= QUICK SORT ================= */
    static void quickSort(int[] arr, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(arr, left, right);
            quickSort(arr, left, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, right);
        }
    }

    static int partition(int[] arr, int left, int right) {
        int pivot = arr[right];          // pivot
        int i = left - 1;
        for (int j = left; j < right; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, right);
        return i + 1;
    }

    /* ================= MERGE SORT ================= */
    static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /* ================= MAIN ================= */
    public static void main(String[] args) {
        int size = 1_000_000;
        int[] original = new int[size];
        Random random = new Random();

        // Sinh mảng ngẫu nhiên
        for (int i = 0; i < size; i++) {
            original[i] = random.nextInt();
        }

        // Dùng cùng dữ liệu đầu vào
        int[] quickArr = original.clone();
        int[] mergeArr = original.clone();

        long startQuick = System.nanoTime();
        quickSort(quickArr, 0, size - 1);
        long endQuick = System.nanoTime();

        long startMerge = System.nanoTime();
        mergeSort(mergeArr, 0, size - 1);
        long endMerge = System.nanoTime();

        long quickTime = (endQuick - startQuick) / 1_000_000;
        long mergeTime = (endMerge - startMerge) / 1_000_000;

        System.out.println("QuickSort time: " + quickTime + " ms");
        System.out.println("MergeSort time: " + mergeTime + " ms");

        if (quickTime < mergeTime)
            System.out.println("=> QuickSort is faster");
        else if (quickTime > mergeTime)
            System.out.println("=> MergeSort is faster");
        else
            System.out.println("=> Similar performance");
    }
}
