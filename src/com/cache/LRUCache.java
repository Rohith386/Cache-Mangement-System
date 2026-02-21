package com.cache;

import com.model.Node;
import java.util.HashMap;

public class LRUCache implements Cache {
    private int capacity;
    private HashMap<Integer, Node> map;
    private Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }

    @Override
    public int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        remove(node);
        insert(node);
        return node.value;
    }

    @Override
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            remove(node);
            insert(node);
        } else {
            if (map.size() == capacity) {
                Node toRemove = tail.prev;
                remove(toRemove);
                map.remove(toRemove.key);
                System.out.println("Evicted LRU Key: " + toRemove.key);
            }
            Node newNode = new Node(key,value);
            insert(newNode);
            map.put(key,newNode);
        }
    }

    @Override
    public void display() {
        Node temp = head.next;
        System.out.print("Cache State: ");
        while(temp != tail) {
            System.out.print("[" + temp.key + ":" + temp.value + "] ");
            temp = temp.next;
        }
        System.out.println();
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
