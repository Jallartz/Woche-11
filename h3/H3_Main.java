package h3;

import java.util.Arrays;

public class H3_Main {

    public static int[] mergeSort(int[] arr) {
        if (arr.length <= 1) return arr;

        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        return merge(mergeSort(left), mergeSort(right));
    }

    private static int[] merge(int[] left, int[] right) {
        int[] res = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length)
            res[k++] = left[i] <= right[j] ? left[i++] : right[j++];

        while (i < left.length) res[k++] = left[i++];
        while (j < right.length) res[k++] = right[j++];

        return res;
    }

    public static void main(String[] args) {
        int[] data = {5, 2, 9, 1, 5, 6, 0, -3, 8};
        System.out.println(Arrays.toString(mergeSort(data)));
    }
}

