import java.util.ArrayList;
public class PascalsTriangleII {
    public static void main(String[] args) {
        int rowIndex = 3;
        ArrayList<Integer> row = new ArrayList<>();
        row.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i - 1; j > 0; j--) {
                int data = row.get(j) + row.get(j - 1);
                row.set(j, data);
            }
            row.add(1);
        }
        System.out.println(row);
    }
}
