import exception.InvalidTableSizeException;
import factory.TableFactory;
import input.InputReader;
import model.TableData;
import renderer.TableRendererInterface;
import config.RenderType;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {
        try {
            InputReader inputReader = TableFactory.createInputReader();
            TableRendererInterface renderer = TableFactory.createRenderer(RenderType.CONSOLE);
            
            Scanner scanner = new Scanner(System.in);
            int size = inputReader.readTableSize(scanner);

            TableData tableData = new TableData(size);

            renderer.render(tableData);
            
            scanner.close();
        } catch (InvalidTableSizeException e) {
            System.err.println("Ошибка валидации: " + e.getMessage());
        }
    }
}
