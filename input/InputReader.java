package input;

import exception.InvalidTableSizeException;

import java.util.Scanner;

public interface InputReader {
    int readTableSize(Scanner scanner) throws InvalidTableSizeException;
}
