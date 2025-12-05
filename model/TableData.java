package model;

public class TableData {
    private final int size;
    private final int[][] data;
    
    public TableData(int size) {
        this.size = size;
        this.data = generateMultiplicationTable(size);
    }
    
    private int[][] generateMultiplicationTable(int size) {
        int[][] table = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
        return table;
    }
    
    public int getSize() {
        return size;
    }
    
    public int[][] getData() {
        return data;
    }
    
    public int getValue(int row, int col) {
        return data[row][col];
    }
}
