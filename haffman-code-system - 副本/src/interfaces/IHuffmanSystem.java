package interfaces;

public interface IHuffmanSystem {
    void printCodes();

    String encode(String text);

    String decode(String encodedText);

    void displayHuffmanTree();
}
