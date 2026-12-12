package AllDataStructures;

public class Stack<T> {
   private T[] data;
   private int top;
   
   @SuppressWarnings("unchecked")
   public Stack() {
      data = (T[]) new Object[5];
      top = -1;
   }
   
   public void push(T item) {
   
      if (top == data.length - 1) {
         @SuppressWarnings("unchecked")
         T[] newData = (T[]) new Object[data.length * 2];
         
         for (int i = 0 ; i < data.length ; i++) {
            newData[i] = data[i];
         }
         
         data = newData;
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
}