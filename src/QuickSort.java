/**
 * @author Mikael
 */
public class QuickSort implements IntSorter {
    /**
     * Detta är metoden som utför själva sorteringen genom att anropa metoden quickSort
     * @param a Arrayen som ska sorteras
     * @author Mikael
     */
    @Override
    public void sort(int[] a) {
        int lo = 0;
        int hi = a.length - 1;

        quickSort(a, lo, hi);

    }

    /**
     * Denna metoden ansvarar för att partionera en inkommande array med hjälp av ett pivot element (p) som en start punkt.
     * Element < om p ska placeras till vänster, element > p ska placeras till höger om p.
     * Vi sätter en begränsning på det som ska sorteras med hjälp av ett startindex (lo) och slutindex (hi).
     * Loopar sedan uppåt med i och nedåt med j för att jämföra element med pivot
     *
     * @param a Arrayen som ska partioneras och sorteras
     * @param lo Startindex för arrayen som sorteras
     * @param hi Slutindex för arrayen som sorteras
     * @return Returnerar värdet som ska bli nya pivot
     * @author Mikael
     *
     */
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

    /**
     * Görs ett byte på två elements platser i en array
     * @param a Arrayen som innehåller elementen som ska bytas
     * @param i Första elementet
     * @param j Andra elementet
     * @author Mikael
     */
    public void exch(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    /**
     * Vår rekursiva quickSort metod som fortsätter att anropas sålänge startindexet (lo) är mindre än slutindexet (hi)
     * @param a Arrayen som ska sorteras
     * @param lo Startindex för gränsen på delarrayen som ska sorteras
     * @param hi Slutindex för gränsen på delarrayen som ska sorteras
     * @author Mikael
     */
    public void quickSort(int[] a, int lo, int hi) {
        while (lo < hi) {
            int p = partition(a, lo, hi);

            if (p - lo < hi - p) {
                quickSort(a, lo, p-1);
                lo = p + 1;
            } else {
                quickSort(a, p+1, hi);
                hi = p -1;
            }
        }
    }
}
