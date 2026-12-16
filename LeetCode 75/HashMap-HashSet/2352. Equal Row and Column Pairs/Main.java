import java.util.*;

public class Main {

    public static int equalPairs(int[][] grid) {

        HashMap<List<Integer>,Integer> rows = new HashMap<>();

        for(int i = 0 ;i <grid.length ; i++)
        {
            List<Integer> row = new ArrayList<>();
            for (int num : grid[i]) {
                row.add(num);
            }
            rows.put(row, rows.getOrDefault(row, 0)+1);
        }
        System.out.println(rows);


        HashMap<List<Integer>, Integer> columns = new HashMap<>();

        for (int i = 0; i < grid[0].length; i++) {
            List<Integer> col = new ArrayList<>();
            
            for (int j = 0; j < grid.length; j++) {
                col.add(grid[j][i]);
            }
            
            columns.put(col, columns.getOrDefault(col, 0) + 1);
        }

        int count = 0; 

        for (Map.Entry<List<Integer>, Integer> entry : columns.entrySet()) {

            List<Integer> col = entry.getKey();
            int colFreq = entry.getValue();

            if (rows.containsKey(col)) {
                count += rows.get(col) * colFreq;
            }
        }


        System.out.println(columns);

        return count;
    }

    public static void main(String[] args) {

        int[][] grid = {{3, 1, 2, 2}, {1, 4, 4, 5}, {2, 4, 2, 2}, {2, 4, 2, 2}};

        int result = equalPairs(grid);

        System.out.println("Equal row-column pairs: " + result);
    }
}