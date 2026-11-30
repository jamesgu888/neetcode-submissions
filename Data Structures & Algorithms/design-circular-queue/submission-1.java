class MyCircularQueue {
    private int[] array;
    private int size;
    private int front;

    public MyCircularQueue(int k) {
        array = new int[k];
        size = 0;
        front = 0;
    }
    
    public boolean enQueue(int value) {
        if (size == array.length) return false;
        
        int idx = (front + size) % array.length;
        array[idx] = value;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if (size == 0) return false;

        front = (front + 1) % array.length;
        size--;
        return true;
    }
    
    public int Front() {
        if (size == 0) return -1;

        return array[front];
    }
    
    public int Rear() {
        if (size == 0) return -1;

        return array[(front + size - 1) % array.length];
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == array.length;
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