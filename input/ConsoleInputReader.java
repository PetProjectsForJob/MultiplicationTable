package input;

import config.TableConfig;
import exception.InvalidTableSizeException;

import java.util.Scanner;

public class ConsoleInputReader implements InputReader {
    
    @Override
    public int readTableSize(Scanner scanner) throws InvalidTableSizeException {
        while (true) {
            System.out.print("Введите размер таблицы (" + 
                TableConfig.MIN_SIZE.getValue() + ".." +
                TableConfig.MAX_SIZE.getValue() + "): ");
            String input = scanner.next().trim();
            
            try {
                validateInput(input);
                return Integer.parseInt(input);
            } catch (InvalidTableSizeException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateInput(String input) throws InvalidTableSizeException {
        if (!input.matches("\\d{1,2}")) {
            throw new InvalidTableSizeException(
                "Ошибка: введите целое число от " + 
                TableConfig.MIN_SIZE.getValue() + " до " + 
                TableConfig.MAX_SIZE.getValue() + ".");
        }
        
        int value = Integer.parseInt(input);
        if (value < TableConfig.MIN_SIZE.getValue() || value > TableConfig.MAX_SIZE.getValue()) {
            throw new InvalidTableSizeException(
                "Ошибка: число должно быть в диапазоне " + 
                TableConfig.MIN_SIZE.getValue() + ".." + 
                TableConfig.MAX_SIZE.getValue() + ".");
        }
    }
}
