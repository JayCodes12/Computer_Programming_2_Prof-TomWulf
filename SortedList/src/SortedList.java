import java.util.ArrayList;

public class SortedList {

    private ArrayList<String> list;

    public SortedList() {
        list = new ArrayList<>();
    }

    public void add(String value) {

        int index = binarySearch(value);

        if (index >= 0) {
            list.add(index, value);
        } else {
            list.add(-(index + 1), value);
        }
    }

    public int binarySearch(String value) {

        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int compare = value.compareToIgnoreCase(list.get(mid));

            if (compare == 0) {
                return mid;
            }
            else if (compare < 0) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return -(low + 1);
    }

    public String get(int index) {
        return list.get(index);
    }

    public int size() {
        return list.size();
    }

    public String displayList() {

        StringBuilder sb = new StringBuilder();

        for (String s : list) {
            sb.append(s).append("\n");
        }

        return sb.toString();
    }
}