import java.util.TreeMap;

public class TreeMapSort implements IntSorter {
    private TreeMap<Integer, Integer> treeMap;

    public TreeMapSort(){
        treeMap = new TreeMap<>();
    }

    @Override
    public void sort(int[] a) {
        for (int i = 0; i < a.length; i++){
            if(!treeMap.containsKey(a[i])){
                treeMap.put(a[i], 1);
            }else {
                int oldValue = treeMap.get(a[i]);
                treeMap.put(a[i], oldValue + 1);
            }
        }

        int index = 0;

        for (int key : treeMap.keySet()) {
            for (int i = 0; i < treeMap.get(key); i++) {
                a[index] = key;
                index++;
            }
        }
        treeMap.clear();
    }



}
