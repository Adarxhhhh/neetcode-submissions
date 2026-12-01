class MyCircularQueue {

    int [] buf;
    int capacity;
    int front;
    int back;
    int size;

    public MyCircularQueue(int k) {
        this.capacity = k;
        buf = new int[k];
        front = 0;
        back = 0;
        size = 0;
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false;

        buf[back] = value;
        back = (back + 1) % capacity;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;
        front = (front + 1) % capacity;
        size--;
        return true;
    }
    
    public int Front() {
        return size == 0 ? -1 : buf[front];
    }
    
    public int Rear() {
        return isEmpty() ? -1 : buf[(back - 1 + capacity) % capacity];
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == capacity;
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