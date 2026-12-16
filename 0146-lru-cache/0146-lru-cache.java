class node{
    int key,pair;
    node next,prev;
    node(int key, int pair){
        this.key = key;
        this.pair = pair;
        next = null;
        prev = null;
    }
}
class LRUCache {
    HashMap<Integer, node> map = new HashMap<>();
    node head = new node(-1,-1);
    node tail = new node(-1,-1);
    int cap, size = 0;
    public LRUCache(int capacity) {
        cap = capacity;
        head.next = tail;
        tail.prev = head;
    }
    public int get(int key) {
        if(map.containsKey(key)){
            node temp = map.get(key);
            node demo = temp;
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
            demo.next = head.next;
            head.next.prev = demo;
            head.next = demo;
            demo.prev = head;
            return demo.pair;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(cap == 0) return;
        // already exists
        if(map.containsKey(key)){
            node temp = map.get(key);
            // temp pr wo node hai
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
            head.next.prev = temp;
            temp.next = head.next;
            temp.prev = head;
            head.next = temp;
            temp.pair = value;
        }else{
            node demo = new node(key,value);
            if(size<cap){
                demo.next = head.next;
                head.next.prev = demo;
                demo.prev = head;
                head.next = demo;
                size++;
            }else{
                node temp = tail.prev;
                map.remove(temp.key);
                temp.prev.next = tail;
                tail.prev = temp.prev;
                demo.next = head.next;
                head.next.prev = demo;
                demo.prev = head;
                head.next = demo; 
            }
            map.put(key,demo);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */