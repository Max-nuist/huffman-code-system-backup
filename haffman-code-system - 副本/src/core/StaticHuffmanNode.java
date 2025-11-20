package core;

public class StaticHuffmanNode {
    int weight;
    int parent;
    int leftChild;
    int rightChild;

    public StaticHuffmanNode(int weight) {
        this.weight = weight;
        this.parent = -1;
        this.leftChild = -1;
        this.rightChild = -1;
    }

}
