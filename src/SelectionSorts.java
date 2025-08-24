import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSorts {
    public static void selectionSort(ArrayList<Students> list, Comparator<Students> comparator) {
        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            // Swap the elements
            if (minIndex != i) {
                Students temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}
