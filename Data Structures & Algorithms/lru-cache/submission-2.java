class LRUCache {
    int cache_capacity;
    HashMap<Integer,DoublyLinkedList>hm;

    DoublyLinkedList head=new DoublyLinkedList();
    DoublyLinkedList tail=new DoublyLinkedList();

    class DoublyLinkedList{
        int key;
        int value;
        DoublyLinkedList prev,next;
    }

    public LRUCache(int capacity) {
        hm=new HashMap<>(capacity);
        this.cache_capacity=capacity;
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        DoublyLinkedList node=hm.get(key);
        if(node!=null){
            remove(key);
            insert(key,node.value);
            return hm.get(key).value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(hm.containsKey(key)){
            remove(key);
            insert(key,value);
        }else{
            if(hm.size()==cache_capacity){
                remove(head.next.key);
                insert(key,value);
            }else{
                insert(key,value);
            }
        }
    }
    public void remove(int key){
        DoublyLinkedList node=hm.get(key);
        node.prev.next=node.next;
        node.next.prev=node.prev;
        hm.remove(node.key);
    }
    public void insert(int key,int value){
        DoublyLinkedList node= new DoublyLinkedList();
        node.key=key;
        node.value=value;
        node.next=tail;
        node.prev=tail.prev;
        tail.prev.next=node;
        tail.prev=node;
        hm.put(key,node);
    }
}
