public static int columnWithMinZeros(int[][] arr) {
    int rows = arr.length;
    int cols = arr[0].length;

    int minZeros = Integer.MAX_VALUE;
    int minCol = -1;

    for (int j = 0; j < cols; j++) {
        int zeroCount = 0;

        for (int i = 0; i < rows; i++) {
            if (arr[i][j] == 0) {
                zeroCount++;
            }
        }

        if (zeroCount < minZeros) {
            minZeros = zeroCount;
            minCol = j;
        }
    }

    return minCol; // returns column index (0-based)
}import java.util.ArrayList;

public static ArrayList<String> findUniqueElements(ArrayList<String> list) {
    ArrayList<String> uniqueList = new ArrayList<>();

    for (String str : list) {
        if (!uniqueList.contains(str)) {
            uniqueList.add(str);
        }
    }

    return uniqueList;
}