import java.util.*;

public class SortByOtherArray {
    public static void main(String[] args) {

        int[] arr1 = {2, 1, 2, 5, 7, 1, 9, 3, 6};
        int[] arr2 = {2, 1, 8, 3};

       HashMap<Integer, Integer> freq = new HashMap<>();
        for (int x : arr1) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        for (int x : arr2) {
            if (freq.containsKey(x)) {
                int count = freq.get(x);
                while (count-- > 0) result.add(x);
                freq.remove(x);
            }
        }

        List<Integer> remaining = new ArrayList<>();
        for (int x : freq.keySet()) {
            int count = freq.get(x);
            while (count-- > 0) remaining.add(x);
        }

        Collections.sort(remaining);
        result.addAll(remaining);

        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
