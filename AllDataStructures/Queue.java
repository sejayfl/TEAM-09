package AllDataStructures;


public class Queue<T> {

   private T[] data;
   private int front;
   private int rear;

   @SuppressWarnings("unchecked")
   public Queue() {
      data = (T[]) new Object[50];
      front = 0;
      rear = -1;
   }

   public void enqueue(T item) {

      if (rear == data.length - 1) {
         System.out.println("Queue is full.");
         return;
      }

      rear++;
      data[rear] = item;
   }

   public T dequeue() {

      if (isEmpty()) {
         return null;
      }

      T item = data[front];
      data[front] = null;
      front++;

      return item;
   }

   public T peek() {

      if (isEmpty()) {
         return null;
      }

      return data[front];
   }
   
   public boolean isFull() {
      return rear == data.length - 1;
   }
   
   public boolean isEmpty() {
      return front > rear;
   }

   public int size() {
      return rear - front + 1;
   }
   
   //for undoLastReservation solution
   public void removeRear() {
      if (isEmpty()) {
         return;
      }

      data[rear] = null;
      rear--;
   }
}
