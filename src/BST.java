import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.NodeEntry> {
    private Node root;
    private int size = 0;


    public class NodeEntry {
        private K key;
        private V value;

        public NodeEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    private class Node {
        private K key;
        private V val;
        private Node left, right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    public int size() { return size; }

    public void put(K key, V val) {
        root = put(root, key, val);
    }

    private Node put(Node x, K key, V val) {
        if (x == null) {
            size++;
            return new Node(key, val);
        }
        int cmp = key.compareTo(x.key);
        if (cmp < 0) x.left = put(x.left, key, val);
        else if (cmp > 0) x.right = put(x.right, key, val);
        else x.val = val;
        return x;
    }


    @Override
    public java.util.Iterator<NodeEntry> iterator() {
        List<NodeEntry> list = new ArrayList<>();
        inorder(root, list);
        return list.iterator();
    }

    private void inorder(Node x, List<NodeEntry> list) {
        if (x == null) return;
        inorder(x.left, list);
        list.add(new NodeEntry(x.key, x.val));
        inorder(x.right, list);
    }


}