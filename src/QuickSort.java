public class QuickSort implements IntSorter {
    @Override
    public void sort(int[] a) {
        int lo = 0;
        int hi = a.length - 1;

        partition(a, lo, hi);

    }

    public void partition(int[] a, int lo, int hi) {
        int p = a[lo];

        int i = lo;
        int j = hi + 1;

        while (i < j) {
            i++;
            j--;
        }
    }

    public void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public void quickSort(int[] a, int lo, int hi) {
        }
    }
}
