public class CircularQueue {
    int size = 4;
    int[] queue = new int[size];
    int front = -1;
    int rear = -1;

    void enqueue(int value) {
        if ((rear + 1) % size == front) {
            System.out.println("Circular Queue is full");
            return;
        }
        if (front == -1) {
            front = 0;
        }
        rear = (rear + 1) % size;
        queue[rear] = value;
        System.out.println("Enqueued: " + value);
    }

    void dequeue() {
        if (front == -1) {
            System.out.println("Circular Queue is empty");
            return;
        }
        System.out.println("Dequeued: " + queue[front]);
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.dequeue();
        q.enqueue(4);
        q.enqueue(5);
    }
}
