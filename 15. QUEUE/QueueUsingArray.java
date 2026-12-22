public class QueueUsingArray {
    int[] queue = new int[5];
    int front = 0;
    int rear = -1;

    void enqueue(int value) {
        if (rear == queue.length - 1) {
            System.out.println("Queue is full");
            return;
        }
        queue[++rear] = value;
        System.out.println("Enqueued: " + value);
    }

    void dequeue() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Dequeued: " + queue[front++]);
    }

    public static void main(String[] args) {
        QueueUsingArray q = new QueueUsingArray();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.dequeue();
        q.dequeue();
    }
}
