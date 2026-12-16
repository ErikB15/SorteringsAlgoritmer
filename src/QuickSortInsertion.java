public class QuickSortInsertion implements IntSorter {
    @Override
    public void sort(int[] a) {
        final int M = 10;
        int lo = 0;
        int hi = a.length - 1;

        quickSort(a, lo, hi, M);
    }
    public int partition(int[] a, int lo, int hi) {

        
        exch(a, i, j);
        return j;
    }

    public void exch(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;

    }

    public void quickSort(int[] a, int lo, int hi, int M) {
        InsertionSorter insSort = new InsertionSorter();

        if (hi - lo <= M) {
            insSort.sort(a);
        }
        else if (lo < hi) {
            int p = partition(a, lo, hi);

            quickSort(a, lo, p-1, M);
            quickSort(a, p+1, hi, M);
        }

    }
}
