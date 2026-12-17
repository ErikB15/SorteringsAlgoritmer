/**
 * @author Mikael
 */

public class QuickSortInsertion implements IntSorter {
    @Override
    public void sort(int[] a) {
        final int M = 250;
        int lo = 0;
        int hi = a.length - 1;

        quickSort(a, lo, hi, M);
    }

    public int partition(int[] a, int lo, int hi) {
        int p = a[lo];

        int i = lo;
        int j = hi + 1;

        while (true) {
            do {
                i++;
            } while (i <= hi && a[i] < p);

            do {
                --j;
            } while (a[j] > p);

            if (i < j) {
                exch(a, i, j);
            }
            else {
                break;
            }
        }
        exch(a, lo, j);
        return j;
    }

    public void exch(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;

    }

    /**
     * Utvecklad quickSort metod som byter över till Insertion Sort när gränsvärdet lo och hi är mindre än M
     * @param a Arrayen som ska sorteras
     * @param lo Startindex för gränsen på delarrayen som ska sorteras
     * @param hi Slutindex för gränsen på delarrayen som ska sorteras
     * @param M Ett värde som avgör när sortering ska byta till Insertion Sort
     * @author Mikael
     */
    public void quickSort(int[] a, int lo, int hi, int M) {
        InsertionSorter insSort = new InsertionSorter();

        while (lo < hi) {
            if (hi - lo + 1 <= M) {
                insSort.sort(a, lo, hi);
                return;
            }
            int p = partition(a, lo, hi);

            if (p - lo < hi - p) {
                quickSort(a, lo, p - 1, M);
                lo = p + 1;
            } else {
                quickSort(a, p + 1, hi, M);
                hi = p - 1;
            }
        }
    }
}
