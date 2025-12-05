package renderer;

import model.TableData;

public class ConsoleTableRenderer implements TableRendererInterface {
    
    @Override
    public void render(TableData tableData) {
        int size = tableData.getSize();
        int maxNumberWidth = digitsCount(size * size);
        int indexColumnWidth = digitsCount(size);

        String cellFormat = "|%" + maxNumberWidth + "d";
        String indexFormat = "%" + indexColumnWidth + "d";

        String separator = buildSeparator(size, maxNumberWidth, indexColumnWidth);

        printHeader(size, cellFormat, indexFormat, separator);
        printTableBody(tableData, cellFormat, indexFormat, separator);
    }

    private String buildSeparator(int sizeTable, int maxNumberWidth, int indexColumnWidth) {
        int separatorLength = indexColumnWidth + sizeTable * (1 + maxNumberWidth);
        StringBuilder separatorBuilder = new StringBuilder(separatorLength);
        separatorBuilder.append("-".repeat(indexColumnWidth));

        for (int i = 0; i < sizeTable; i++) {
            separatorBuilder.append("+");
            separatorBuilder.append("-".repeat(maxNumberWidth));
        }

        return separatorBuilder.toString();
    }

    private void printHeader(int sizeTable, String cellFormat, String indexFormat, String separator) {
        System.out.print(" ".repeat(indexFormat.length() - 1));
        for (int j = 1; j <= sizeTable; j++) {
            System.out.printf(cellFormat, j);
        }
        System.out.println();
        System.out.println(separator);
    }

    private void printTableBody(TableData tableData, String cellFormat, String indexFormat, String separator) {
        int size = tableData.getSize();
        
        for (int i = 1; i <= size; i++) {
            System.out.printf(indexFormat, i);
            for (int j = 1; j <= size; j++) {
                System.out.printf(cellFormat, tableData.getValue(i - 1, j - 1));
            }
            System.out.println();
            System.out.println(separator);
        }
    }

    private int digitsCount(int number) {
        int count = 0;
        while (number > 0) {
            number /= 10;
            count++;
        }
        return count;
    }
}
