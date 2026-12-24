package LRUCache;

import java.util.HashMap;
import java.util.Map;

public class LRU {

    private int capacity;
    private Node head;
    private Node tail;
    Map<Integer,Node> map;

    public LRU(int capacity){
        this.capacity=capacity;
        this.map=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }


    public int get(int key){
        if(!map.containsKey(key)){
            System.out.println("Key not found");
            return -1;
        }
        Node node=map.get(key);
        remove(node);
        insertAtHead(node);
        System.out.println(node.value);
        return node.value;
    }

    public void put(int key, int value){

        if(map.containsKey(key)){
            Node node=map.get(key);
            node.value=value;
            remove(node);
            insertAtHead(node);
        }else{
            if(map.size()==capacity){
                map.remove(tail.prev.key);
                remove(tail.prev);
            }
            Node node=new Node(key, value);
            map.put(key,node);
            insertAtHead(node);
        }
    }



    public void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    public void insertAtHead(Node node){
        node.next=head.next;
        node.next.prev=node;
        head.next=node;
        node.prev=head;



    }

}
