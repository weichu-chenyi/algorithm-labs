import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/** 原地快速排序：右端元素为基准，使用 Lomuto 分区。 */
public class QuickSortDemo {
    private static final int INSERTION_SORT_THRESHOLD = 16;

    public static void quickSort(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("数组不能为 null");
        }
        quickSort(values, 0, values.length - 1);
    }

    private static void quickSort(int[] values, int left, int right) {
        if (left >= right) {
            return;
        }
        int pivotIndex = partition(values, left, right);
        quickSort(values, left, pivotIndex - 1);
        quickSort(values, pivotIndex + 1, right);
    }

    private static int partition(int[] values, int left, int right) {
        int pivot = values[right];
        int boundary = left;
        for (int scan = left; scan < right; scan++) {
            if (values[scan] <= pivot) {
                swap(values, boundary++, scan);
            }
        }
        swap(values, boundary, right);
        return boundary;
    }

    /** 工程优化版：随机基准、尾递归消除、小区间插入排序。 */
    public static void optimizedQuickSort(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("数组不能为 null");
        }
        optimizedQuickSort(values, 0, values.length - 1);
    }

    private static void optimizedQuickSort(int[] values, int left, int right) {
        while (right - left + 1 > INSERTION_SORT_THRESHOLD) {
            int randomIndex = ThreadLocalRandom.current().nextInt(left, right + 1);
            swap(values, randomIndex, right);
            int pivotIndex = partition(values, left, right);

            // 仅递归较短的一边，较长的一边交给循环，栈深限制为 O(log n)。
            if (pivotIndex - left < right - pivotIndex) {
                optimizedQuickSort(values, left, pivotIndex - 1);
                left = pivotIndex + 1;
            } else {
                optimizedQuickSort(values, pivotIndex + 1, right);
                right = pivotIndex - 1;
            }
        }
        insertionSort(values, left, right);
    }

    private static void insertionSort(int[] values, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int current = values[i];
            int j = i - 1;
            while (j >= left && values[j] > current) {
                values[j + 1] = values[j--];
            }
            values[j + 1] = current;
        }
    }

    private static void swap(int[] values, int i, int j) {
        int temporary = values[i];
        values[i] = values[j];
        values[j] = temporary;
    }

    public static void main(String[] args) {
        int[] basic = {9, 3, 7, 1, 8, 2, 5, 4, 6};
        quickSort(basic);
        System.out.println("基础版：" + Arrays.toString(basic));

        int[] optimized = {9, 3, 7, 1, 8, 2, 5, 4, 6};
        optimizedQuickSort(optimized);
        System.out.println("优化版：" + Arrays.toString(optimized));
    }
}
