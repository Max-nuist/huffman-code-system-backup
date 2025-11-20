package core;

import interfaces.IHuffmanSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StaticHuffmanSystem implements IHuffmanSystem {
    StaticHuffmanNode[] tree;
    Map<Character, String> huffmanCodes;
    Map<Character, Integer> frequencies;
    List<Character> characters;
    int leafCount;

    public StaticHuffmanSystem(Map<Character, Integer> frequencies) {
        this.frequencies = frequencies;
        this.leafCount = frequencies.size();
        this.characters = new ArrayList<>(frequencies.keySet());
        this.huffmanCodes = new HashMap<>();

        int totalNodes = 2 * leafCount - 1;
        this.tree = new StaticHuffmanNode[totalNodes];
        buildStaticHuffmanTree();
        generateStaticHuffmanCodes();
    }


    private void buildStaticHuffmanTree() {
        // init leaf nodes
        for (int i = 0; i < leafCount; i++) {
            char character = characters.get(i);
            tree[i] = new StaticHuffmanNode(frequencies.get(character));
        }
        // 初始化 n-1 个非叶子节点 (数组 n 到 2n-2)
        for (int i = leafCount; i < tree.length; i++) {
            tree[i] = new StaticHuffmanNode(0); // 权值暂时为0
        }

        // 循环 n-1 次，构建 n-1 个父节点
        for (int i = 0; i < leafCount - 1; i++) {
            int min1_idx = -1, min2_idx = -1; // 两个最小权值节点的索引

            // --- 核心步骤: 找出两个无父节点且权值最小的节点 ---
            long min1_weight = Long.MAX_VALUE, min2_weight = Long.MAX_VALUE;
            for (int j = 0; j < leafCount + i; j++) {
                if (tree[j].parent == -1) { // 确保是无父节点的
                    if (tree[j].weight < min1_weight) {
                        min2_weight = min1_weight;
                        min2_idx = min1_idx;
                        min1_weight = tree[j].weight;
                        min1_idx = j;
                    } else if (tree[j].weight < min2_weight) {
                        min2_weight = tree[j].weight;
                        min2_idx = j;
                    }
                }
            }

            // --- 合并节点 ---
            int parentIndex = leafCount + i;
            tree[parentIndex].weight = tree[min1_idx].weight + tree[min2_idx].weight;
            tree[parentIndex].leftChild = min1_idx;
            tree[parentIndex].rightChild = min2_idx;

            tree[min1_idx].parent = parentIndex;
            tree[min2_idx].parent = parentIndex;
        }
    }

    private void generateStaticHuffmanCodes() {
        for (int i = 0; i < leafCount; i++) {
            StringBuilder codeBuilder = new StringBuilder();
            int currentIdx = i;
            int parentIdx = tree[currentIdx].parent;

            // 从叶子节点向上回溯到根节点
            while (parentIdx != -1) {
                if (tree[parentIdx].leftChild == currentIdx) {
                    codeBuilder.append('0');
                } else {
                    codeBuilder.append('1');
                }
                currentIdx = parentIdx;
                parentIdx = tree[currentIdx].parent;
            }
            // 因为是从下往上生成的，所以需要反转
            huffmanCodes.put(characters.get(i), codeBuilder.reverse().toString());
        }

    }

    public void printCodes() {
        System.out.println("--- Huffman Code Table (Static Structure) ---");
        huffmanCodes.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    char character = entry.getKey();
                    String charDisplay = (character == ' ') ? "SPACE" : String.valueOf(character);
                    System.out.println("character: " + charDisplay + " | encode: " + entry.getValue());
                });
        System.out.println("-----------------------------------");
    }

    public String encode(String text) {
        StringBuilder encodedText = new StringBuilder();
        for (char character : text.toCharArray()) {
            encodedText.append(huffmanCodes.get(character));
        }
        return encodedText.toString();
    }

    public String decode(String encodedText) {
        StringBuilder decodedText = new StringBuilder();
        int currentIndex = tree.length - 1; // 从根节点开始
        for (char bit : encodedText.toCharArray()) {
            if (bit == '0') {
                currentIndex = tree[currentIndex].leftChild;
            } else {
                currentIndex = tree[currentIndex].rightChild;
            }

            // 如果是叶子节点
            if (tree[currentIndex].leftChild == -1 && tree[currentIndex].rightChild == -1) {
                decodedText.append(characters.get(currentIndex));
                currentIndex = tree.length - 1; // 回到根节点
            }
        }
        return decodedText.toString();
    }

    // 显示静态树比较复杂，可以简化为打印数组信息
    public void displayHuffmanTree() {
        System.out.println("--- Static Huffman tree array representation ---");
        System.out.println("Index\tWeight\tParent\tLChild\tRChild");
        for (int i = 0; i < tree.length; i++) {
            StaticHuffmanNode node = tree[i];
            System.out.printf("%d\t%d\t%d\t%d\t%d\n", i, node.weight, node.parent, node.leftChild, node.rightChild);
        }
        System.out.println("-----------------------------");
    }

}
