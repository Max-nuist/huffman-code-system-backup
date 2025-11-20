package core;

import interfaces.IHuffmanSystem;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanSystem implements IHuffmanSystem {
    private HuffmanNode root; //Root node of the Huffman Tree
    private Map<Character, String> huffmanCodes; //Map to store character-to-code mappings
    private final Map<Character, Integer> frequencies; // Map to store character frequencies

    public HuffmanSystem(Map<Character, Integer> frequencies) {
        this.frequencies = frequencies;
        this.huffmanCodes = new HashMap<>();
        buildHuffmanTree();
        generateCodes();
    }

    /**
     * Build the Huffman Tree using a priority queue
     * Nodes with lower frequency will be placed at the front of the queue
     */
    public void buildHuffmanTree() {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        // Add all characters and their frequencies as leaf nodes to the priority queue
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }
        // Combine nodes until only one node (the root) remains
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll(); // get the node with the smallest frequency in the queue
            HuffmanNode right = pq.poll(); // get the next node with the smallest frequency in the queue
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right); // Create a parent node with the combined frequency
            pq.add(parent); // add the parent node to the priority queue
        }
        this.root = pq.poll(); // the root node will be the last node left in the priority queue
    }

    public void generateCodes() {
        generateCodesRecursive(this.root, ""); // start recursive code generation from root node
    }

    // Recursive helper method to generate Huffman codes.
    public void generateCodesRecursive(HuffmanNode node, String code) {
        if (node == null) {
            return;
        }
        // if the node is a leaf node, add its character and code to the map "huffmanCodes"
        if (node.isLeaf()) {
            this.huffmanCodes.put(node.character, code);
            return;
        }
        // Traverse the left and right subtrees with updated codes
        generateCodesRecursive(node.left, code + "0");
        generateCodesRecursive(node.right, code + "1");
    }

    public void printCodes() {
        System.out.println("--- Huffman Code Table(Dynamic Structure) ---");
        huffmanCodes.
                entrySet().
                stream().
                sorted(Map.Entry.comparingByKey()).
                forEach(entry ->
                {
                    char character = entry.getKey();
                    // Display "SPACE" for the space character for better readability
                    String charDisplay = (character == ' ') ? "SPACE" : String.valueOf(character);
                    System.out.println("character: " + charDisplay + " | encode: " + entry.getValue());
                });
        System.out.println("--------------------");

    }

    // Encodes a given text using the generated Huffman codes.
    public String encode(String text) {
        StringBuilder encodedText = new StringBuilder();
        for (char character : text.toCharArray()) {
            if (huffmanCodes.containsKey(character)) {
                encodedText.append(huffmanCodes.get(character)); // append the Huffman code for the character
            } else {
                System.out.println("ERROR:" + "Character not found in Huffman Code Table: " + character);
            }
        }
        return encodedText.toString();
    }

    public String decode(String encodedText) {
        StringBuilder decodedText = new StringBuilder();
        HuffmanNode current = this.root;
        for (int i = 0; i < encodedText.length(); i++) {
            char bit = encodedText.charAt(i);
            // Traverse left subtree for '0' and right subtree for '1'
            if (bit == '0') {
                current = current.left;
            } else if (bit == '1') {
                current = current.right;
            }
            // If a leaf node is reached, add the character to the decoded text
            if (current != null && current.isLeaf()) {
                decodedText.append(current.character);
                current = this.root;
            }
        }
        return decodedText.toString();
    }

    // Display the Huffman tree
    public void displayHuffmanTree() {
        System.out.println("--- Huffman Tree(Dynamic Structure) ---");
        displayHuffmanTreeRecursive(this.root, "", true);
        System.out.println("--------------------");
    }

    // Recursive helper method to display the Huffman tree
    public void displayHuffmanTreeRecursive(HuffmanNode node, String prefix, boolean isTail) {
        if (node != null) {
            System.out.print(prefix + (isTail ? "└── " : "├── "));
            if (node.isLeaf()) {
                String charDisplay = (node.character == ' ') ? "SPACE" : "'" + node.character + "'";
                System.out.println(charDisplay + " [freq:" + node.frequency + "]");
            } else {
                System.out.println("● [freq:" + node.frequency + "]");
            }

            String childPrefix = prefix + (isTail ? "    " : "│   ");
            if (node.left != null || node.right != null) {
                displayHuffmanTreeRecursive(node.right, childPrefix, false);
                displayHuffmanTreeRecursive(node.left, childPrefix, true);
            }
        }
    }
}
