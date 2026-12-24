package LRUCache;

public class Node {
    public int key;
    public int value;
    public Node next;
    public Node prev;

    Node(int key,int value){
        this.key=key;
        this.value=value;
    }

}
