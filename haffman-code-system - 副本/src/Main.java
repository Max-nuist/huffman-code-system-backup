import core.HuffmanSystem;
import core.StaticHuffmanSystem;
import interfaces.IHuffmanSystem;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static IHuffmanSystem huffmanSystem;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = getUserChoice();
            switch (choice) {
                case 1:
                    initializeSystem();
                    break;
                case 2:
                    encodeText();
                    break;
                case 3:
                    decodeText();
                    break;
                case 4:
                    displayHuffmanTree();
                    break;
                case 5:
                    printCodes();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // this function is used to show menu of Huffman System
    private static void showMenu() {
        System.out.println("===Huffman System Menu===");
        System.out.println("1. Initialize System");
        System.out.println("2. Encode Text");
        System.out.println("3. Decode Text");
        System.out.println("4. Display Huffman Tree");
        System.out.println("5. Print Codes");
        System.out.println("0. Exit");
        System.out.println("==========================");
        System.out.print("Please Enter your choice: ");
    }

    // this function is used to get user choice
    private static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Clear the invalid input
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear the newline character
        return choice;
    }

    // this function is used to initialize Huffman System
    private static void initializeSystem() {
        System.out.println("Please choose the way to init the system:");
        System.out.println("1. init From File");
        System.out.println("2. init From Keyboard");
        int choice = getUserChoice();
        Map<Character, Integer> frequencies;
        switch (choice) {
            case 1:
                frequencies = getFrequenciesFromFile("src/data/data.txt");
                break;
            case 2:
                frequencies = getFrequenciesFromKeyboard();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                return;
        }

        System.out.println("Initializing System...");

        if (frequencies != null) {
            System.out.println("Please select the storage structure for the Huffman tree:");
            System.out.println("1. Dynamic storage structure (linked)");
            System.out.println("2. Static storage structure (array)");
            int structChoice = getUserChoice();
            switch (structChoice) {
                case 1:
                    huffmanSystem = new HuffmanSystem(frequencies);
                    break;
                case 2:
                    huffmanSystem = new StaticHuffmanSystem(frequencies);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    return;
            }
            System.out.println("Huffman Tree has been initialized:");
            huffmanSystem.printCodes();
        } else {
            System.out.println("Failed to initialize system.");
        }
    }

    // this function is used to encode text
    private static void encodeText() {
        if (huffmanSystem == null) {
            System.out.println("Huffman System is not initialized.Please enter 1 to initialize");
            return;
        }
        System.out.print("Please Enter text to encode: ");
        String text = scanner.nextLine();
        String encodedText = huffmanSystem.encode(text);
        System.out.println("Encoded Text: " + encodedText);
    }

    // this function is used to decode text
    private static void decodeText() {
        if (huffmanSystem == null) {
            System.out.println("Huffman System is not initialized.Please enter 1 to initialize");
            return;
        }
        System.out.print("Please Enter text to decode: ");
        String text = scanner.nextLine();
        if (!text.matches("[01]+")) {
            System.out.println("Invalid input. Please enter a binary string(only contains 0 and 1).");
            return;
        }
        String decodedText = huffmanSystem.decode(text);
        System.out.println("Decoded Text: " + decodedText);
    }

    private static void displayHuffmanTree() {
        if (huffmanSystem == null) {
            System.out.println("Huffman System is not initialized.Please enter 1 to initialize");
            return;
        }
        huffmanSystem.displayHuffmanTree();
    }

    private static void printCodes() {
        if (huffmanSystem == null) {
            System.out.println("Huffman System is not initialized.Please enter 1 to initialize");
            return;
        }
        huffmanSystem.printCodes();
    }

    // this function is used to get frequencies from keyboard
    private static Map<Character, Integer> getFrequenciesFromFile(String fileName) {
        Map<Character, Integer> map = new HashMap<>();
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            System.out.println("Successfully load frequencies from " + fileName);
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split("\\s+");
                if (parts.length == 2) {
                    char character = (parts[0].equalsIgnoreCase("SPACE")) ? ' ' : parts[0].charAt(0);
                    int frequency = Integer.parseInt(parts[1]);
                    map.put(character, frequency);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.print("ERROR:" + "File not found: " + fileName);
            return null;
        } catch (NumberFormatException e) {
            System.err.print("ERROR:" + "Invalid number format in file: " + fileName);
            return null;
        }
        return map;
    }

    // this function is used to get frequencies from keyboard
    private static Map<Character, Integer> getFrequenciesFromKeyboard() {
        Map<Character, Integer> map = new HashMap<>();
        System.out.println("Please enter the number of characters: ");
        int n = getUserChoice();
        System.out.println("Please enter" + " " + n + " " + "characters and their frequencies separated by a space(format:char freq,one char each line):");
        for (int i = 0; i < n; i++) {
            System.out.println(i + 1 + ". ");
            String[] parts = scanner.nextLine().split("\\s+");
            if (parts.length == 2) {
                try {
                    char character = (parts[0].equalsIgnoreCase("SPACE")) ? ' ' : parts[0].charAt(0);
                    int frequency = Integer.parseInt(parts[1]);
                    map.put(character, frequency);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format. Please enter a valid number.");
                    i--;
                }
            } else {
                System.out.println("Invalid input. Please enter a valid character and its frequency separated by a space.");
                i--;
            }

        }
        return map;
    }
}
