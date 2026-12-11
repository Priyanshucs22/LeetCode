class LRUCache {
    class Node{
        int key;
        int val;
        Node next;
        Node prev;
        Node(int key,int val){
            this.key = key;
            this.val = val;
            this.next = null;
            this.prev = null;
        }
    }

    Node head = new Node(-1,-1);
    Node tail = new Node(-1,-1);
    int size;
    HashMap<Integer,Node> map = new HashMap<>();
    public LRUCache(int capacity) {
        this.size = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(map.isEmpty() || !map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        remove(node);
        move(node);
        return node.val;
    }
    public void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    public void move(Node node){
        node.next = head.next;
        head.next.prev = node;
        node.prev = head;
        head.next = node;
    }
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            remove(node);
            node.val = value;
            move(node);
            map.put(key,node);
            return;
        }
        if(size==map.size()){
            Node rem = tail.prev;
            remove(rem);
            map.remove(rem.key);
        }
        Node node = new Node(key,value);
        map.put(key,node);
        move(node);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */