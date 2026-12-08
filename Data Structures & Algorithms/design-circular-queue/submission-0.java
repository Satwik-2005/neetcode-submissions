class MyCircularQueue {

    private int[] queue;
    private int front;
    private int size;

    public MyCircularQueue(int k) {
        queue = new int[k];
        front = 0;
        size = 0;
    }

    public boolean enQueue(int value) {
        if(isFull())
            return false;

        int rear = (front + size) % queue.length;
        queue[rear] = value;
        size++;

        return true;
    }

    public boolean deQueue() {
        if(isEmpty())
            return false;

        front = (front + 1) % queue.length;
        size--;

        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : queue[front];
    }

    public int Rear() {
        return isEmpty() ? -1 : queue[(front + size - 1) % queue.length];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == queue.length;
    }
}