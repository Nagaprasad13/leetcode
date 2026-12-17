class MyCircularQueue {
    class Node{
        int val=0;
        Node next;
        public Node(int val){
            this.val=val;
        }
    }
    Node front;
    Node rear;
    int size=0;
    int capacity=0;
    public MyCircularQueue(int k) {
        this.capacity=k;
    }
    
    public boolean enQueue(int val) {
        if(isFull()){
            return false;
        }
        Node newNode=new Node(val);
        if(size==0){
            front=rear=newNode;
            rear.next=front;
        }
        else{
            rear.next=newNode;
            rear=newNode;
            rear.next=front;
        }
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(size==0){
            return false;
        }
        if(size==1){
            front=rear=null;
        }
        else{
            front=front.next;
            rear.next=front;
        }
        size--;
        return true;
    }
    
    public int Front() {
        if(front==null){
            return -1;
        }
        return front.val;
    }
    
    public int Rear() {
        if(rear==null){
            return -1;
        }
        return rear.val;
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size==capacity;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */