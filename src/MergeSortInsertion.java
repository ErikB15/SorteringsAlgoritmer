public class MergeSortInsertion implements IntSorter{

    @Override
    public void sort(int[] a) {

        // Den ska inte välja vilken metod den kör, den ska köra merge/quicksort TILLS M är uppnått då ska den byta till insertion.
        
        int M = 100;
        if(a.length >= M){
            System.out.println("mergeSort");
            MergeSort mergeSort = new MergeSort();
            mergeSort.sort(a);
        } else{
            System.out.println("insertionSort");
            InsertionSorter insertionSorter = new InsertionSorter();
            insertionSorter.sort(a);
        }
    }
}
