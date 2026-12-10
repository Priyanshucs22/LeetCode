class LRUCache {
    ArrayList<int[]> l = new ArrayList<>();
    int size = 0;
    public LRUCache(int capacity) {
        size = capacity;
    }
    
    public int get(int key) {
        for(int i=0;i<l.size();i++){
            if(l.get(i)[0] == key){
                int val = l.get(i)[1];
                l.remove(i);
                l.add(new int[]{key,val});
                return val;
            }
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(!l.isEmpty()){
            for(int i=0;i<l.size();i++){
                if(l.get(i)[0] == key){
                    l.remove(i);
                    l.add(new int[]{key, value});
                    return ;
                }
            }
        }
        l.add(new int[]{key,value});
        if(l.size()>size){
            l.remove(0);
        }
        return ;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */