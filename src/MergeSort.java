/**
 * @author Erik
 */
public class MergeSort implements IntSorter{
    /**
     * Här är själva "mergesorten" (sorteringsmetoden som ärver från metoden sort)
     * MergeSort är ju att man delar up arrayn i mindre bitar sen ska det slås ihop.
     * Den är uppdelad i 2 mindre metoder "divideArray" och "MergeArray". Uppdelat för att göra det enkelt
     * @param a Det vi ska sortera
     * @author Erik
     */
    @Override
    public void sort(int[] a) {
        int[] tempArray = new int[a.length];

        int lo = 0;
        int hi = a.length - 1;

        divideArray(a, tempArray, lo, hi);
    }

    /**
     * Metoder delar upp arrayen. Först kollar vi om det finns 1 element i arrayn,
     * är det det så retunerar vi direkt. Finns då inget att sortera.
     * Vi gör sedan ett rekursivt anrop på dividearray metoden. en för vänstra/lägra halvan och en för högra/högre halva.
     * Bättre mer detaljerad förklaring finns i mergeSortInsertion klassen om exakt hur merge metoden fungerar. läs den också, orkar inte föra över den hit nu
     *
     * @param arrayToDivide Orginalarrayn som ska sorteras
     * @param tempArray som anänds för att spara värden medan delarna slås ihop
     * @param lo första indexet i den del av arrayn som ska bhandlas.
     * @param hi sista indexet i den delen av arrayn som ska behandlas.
     */
    public void divideArray(int[] arrayToDivide, int[] tempArray, int lo, int hi){
        if (hi <= lo){
            return;
        }

        int mid = lo + (hi - lo) / 2;

        divideArray(arrayToDivide, tempArray, lo, mid);
        divideArray(arrayToDivide, tempArray, mid + 1, hi);

        mergeArray(arrayToDivide, tempArray, lo, mid, hi);
    }

    /**
     * Slår ihop två redan uppdelade delar av arrayen i sorterad ordning.
     * Först kopieras den aktuella delen av orginalarrayen till temp, så att
     * orginalvärdena finns kvar medan vi skriver tillbaka värden i rätt ordnig.
     *
     * Därefter jämförs värden från vänster och höger del. Det minste värdet
     * skrivs till nästa lediga position i orginalarrayn. Om en av delarna tar slut kopieras de återstående värdena från den delen
     *
     * @param array Orginalarrayen där de sortader värdena skrivs tillbaka
     * @param temp Temporär array som innehåller kopian av de aktuella delen
     * @param lo Första indexet i delen som ska slås ihop
     * @param mid sista indexet i vänstra halvan
     * @param hi sista indexet i högre delen.
     */

    public void mergeArray(int[] array, int[] temp, int lo, int mid, int hi) {
        for(int i = lo; i <= hi; i++) {
            temp[i] = array[i];
        }

        int j = lo;
        int k = mid + 1;

        for(int i = lo; i <= hi; i++) {

            if(j > mid){
                array[i] = temp[k];
                k++;
            } else if(k > hi){
                array[i] = temp[j];
                j++;
            } else if(temp[j] <= temp[k]){
                array[i] = temp[j];
                j++;
            } else{
                array[i] = temp[k];
                k++;
            }
        }
    }
}
