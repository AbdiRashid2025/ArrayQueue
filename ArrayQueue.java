public class ArrayQueue {

    private int front, rear, count;

    private static final int DEFAULT_CAPACITY = 4;

    private int capacity;

    private Job[] queue;

    // Constructor
    public ArrayQueue(int initialCapacity) {

        front = rear = count = 0;

        capacity = initialCapacity;

        queue = new Job[initialCapacity];
    }

    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    // OPERATIONS

    // enqueue
    public void enqueue(Job element) {

        if (isFull())
            expandCapacity();

        queue[rear] = element;

        rear = (rear + 1) % queue.length;

        count++;
    }

    // expand capacity
    public void expandCapacity() {

        Job[] larger = new Job[queue.length * 2];

        for (int i = 0; i < count; i++) {

            larger[i] = queue[front];

            front = (front + 1) % queue.length;
        }

        front = 0;
        rear = count;
        queue = larger;
        System.out.println("Expanded!");
    }

    // dequeue
    public Job dequeue() {

        if (isEmpty()) {

            System.out.println("Queue is Empty!");

            return null;
        }

        Job removedElement = queue[front];

        queue[front] = null;

        front = (front + 1) % queue.length;

        count--;

        return removedElement;
    }

    // isEmpty
    public boolean isEmpty() {

        return count == 0;
    }

    // size
    public int size() {

        return count;
    }

    // isFull
    public boolean isFull() {

        return count == queue.length;
    }

    // first
    public Job first() {

        if (isEmpty()) {

            System.out.println("Queue is Empty!");

            return null;
        }

        return queue[front];
    }


    // displayAll
    public void displayAll() {

        if (isEmpty()) {

            System.out.println("Queue is Empty!");

            return;
        }

        int index = front;

        for (int i = 0; i < count; i++) {

            queue[index].displayJob();

            index = (index + 1) % queue.length;
        }
    }


    // reset queue
    public void reset() {

        front = 0;
        rear = 0;
        count = 0;

        for (int i = 0; i < queue.length; i++) {
            queue[i] = null;
        }

        System.out.println("Queue has been cleared!");
    }


}





