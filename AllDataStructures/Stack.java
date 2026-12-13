package AllDataStructures;

public class Stack<T> {
   private T[] data;
   private int top;
   
   @SuppressWarnings("unchecked")
   public Stack() {
      data = (T[]) new Object[50];
      top = -1;
   }
   
   public void push(T item) {
   
      if (isFull()) {
         System.out.println("Stack is full.");
         return;
      }

      top++;
      data[top] = item;         
   }
   
   public T pop() {
   
      if (top == -1) {
         return null;
      
      } else {
         T recover = data[top];
         data[top] = null;
         top--;
         return recover;
      }
   }
   
   public T peek() {
   
      if (top == -1) {
         return null;
         
      } else {
         return data[top];
      }
   }
   
   public boolean isFull() {
      return top == data.length - 1;
   }
   
   public boolean isEmpty() {
      return top == -1;
   }
   
   public int size() {
      return top + 1;
   }
   
   //for returnBorrowedBook solution
   public void removeBottom() {
      if (isEmpty()) {
         return;
      }

      for (int i = 0; i < top; i++) {
         data[i] = data[i + 1];
      }

      data[top] = null;
      top--;
   }

}