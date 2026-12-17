/**
 * @author Erik
 */
public class MergeSortInsertion implements IntSorter{

    /**
     * okej så basiclly, den sorterar,
     *
     * @param a arrayn som ska sorteras
     */

    @Override
    public void sort(int[] a) {
        int M = 250; //värdet ska vi ändra, just ny test
        int[] tempArray = new int[a.length];
        int lo = 0;
        int hi = a.length - 1;

        divideArray(a, tempArray, lo, hi, M);
     }

    /**
     * Här kommer det roliga, vi jämför först för att se om det endast är ett element kvar efter uppdelaning. Är det bara ett element så finns det inget att sortera
     * Sedan kollar vi om den uppdelade arrayn är mindre än M, är den det så kör vi insertionSort istället
     * Är den inte mindre än M så kör vi ännu en uppdelning(divideArray) tills M är större.
     *
     * @param array "Orginal" Arrayen som ska sorteras, antigen hela eller en del, beronde på hur långt in i de rekursiva anropen vi är
     * @param tempArray den temporära arrayn
     * @param lo första indexet i listan
     * @param hi sista indexet i listan
     * @param M Värdet vi sätter för att avgöra när vi ska gå över till insertionSort istället.
     */

     public void divideArray(int[] array, int[] tempArray, int lo, int hi, int M){
        if(hi <= lo){
            return;
        }

        if(hi - lo +1 < M){
            InsertionSorter insertionSorter = new InsertionSorter();
            insertionSorter.sort(array, lo, hi);
            return;
        }
        int mid = lo + (hi - lo) / 2;
        divideArray(array, tempArray, lo, mid, M);
        divideArray(array, tempArray, mid + 1, hi, M);
        mergeArray(array, tempArray, lo, mid, hi);

     }

    /**
     * Exakt samma princip som i mergeArray klassens mergeSort. Hade egentligen typ bara anropat den istället men woomp woomp
     * Den fungerar kort såhär: kopierar över lägsta värdet i den array den ska merga i till temporär arrayn, sen upp till högst värdet.
     * Sen loopar vi igenom hela den arrayn från lähgst till högst och jämför 4 olika utfall och kopierar över det värdet som blir uppfyllt av vilkoren
     *
     * De 4 utfallen är antigen
     * 1: Är vänstra halvan slut? om sant så tar vi från höger halva
     * 2: Är högra halvan slut? om sant så måste vi flytta över från vänster
     * 3: Är värdet från vänster hög lägre eller lika med värdet från höger? om sant ta det vänstra
     * 4: Sista utfall, vi tar värdet från höger
     *
     * @param arrayToMerge "Orgonal" arrayen
     * @param temp temporär array
     * @param lo lägsta index
     * @param mid mellersta index avrundat nedåt
     * @param hi högsta index
     */
     public void mergeArray(int[] arrayToMerge, int[] temp, int lo, int mid, int hi){
        for(int i = lo; i <= hi; i++){
            temp[i] = arrayToMerge[i];
        }

        int j = lo;
        int k = mid + 1;

        for(int i = lo; i <= hi; i++){

            if(j > mid){
                arrayToMerge[i] = temp[k];
                k++;
            } else if(k > hi){
                arrayToMerge[i] = temp[j];
                j++;
            } else if(temp[j] <= temp[k]){
                arrayToMerge[i] = temp[j];
                j++;
            } else{
                arrayToMerge[i] = temp[k];
                k++;
            }
        }
     }
    }