import java.util.*;
public class SortByFreq {
    public static void main(String[] args) {
        Integer[] arr = {4, 5, 6, 5, 4, 3};
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i:arr)
        {
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
         Arrays.sort(arr, (a, b) -> {
            if (!hm.get(a).equals(hm.get(b))) {
                return hm.get(a) - hm.get(b); 
            }
            return a - b; 
        });
        for(int i:arr)
        {
            System.out.print(i+" ");
        }

    }
}
