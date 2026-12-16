public class InsertionSorter implements IntSorter {

    public void sort(int[] a) {
        sort(a, 0, a.length - 1);
    }

    public void sort(int[] array, int lo, int hi){
        for(int i = lo + 1; i <= hi; i++){
            for (int j = i; j > lo && array[j] < array[j - 1]; j--){
                int x = array[j];
                array[j] = array[j-1];
                array[j-1] = x;
            }
        }
    }
}
