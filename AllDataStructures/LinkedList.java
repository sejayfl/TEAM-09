package AllDataStructures;

public class LinkedList<T> {
   Node<T> head;
   int size;

   public LinkedList() {
      head = null;
      size = 0;
   }

   public LinkedList(T data) {
      head = new Node<>(data);
      size = 1;
   }

   public void add(T data) {
      Node<T> newNode = new Node<>(data);

      if (head == null) {
         head = newNode;
      } else {
         Node<T> current = head;

         while (current.next != null) {
            current = current.next;
         }

         current.next = newNode;
      }

      size++;
   }

   public void addFirst(T data) {
      Node<T> newNode = new Node<>(data);
   
      newNode.next = head;
      head = newNode;

      size++;
   }

   public void removeFirst() {
      if (head == null) {
         System.out.println("List is empty.");
         return;
      }

      head = head.next;
      size--;
   }

   public void removeLast() {
      if (head == null) {
         System.out.println("List is empty.");
         return;
      }

      if (head.next == null) {
         head = null;
      } else {
         Node<T> current = head;

         while (current.next.next != null) {
            current = current.next;
         }

         current.next = null;
      }

      size--;
   }

   public T get(int index) {
      if (index < 0 || index >= size) {
         throw new IndexOutOfBoundsException("Invalid index.");
      }

      Node<T> current = head;

      for (int i = 0; i < index; i++) {
         current = current.next;
      }

      return current.data;
   }

   public boolean contains(T data) {
      Node<T> current = head;

      while (current != null) {
         if (current.data.equals(data)) {
            return true;
         }

         current = current.next;
      }

      return false;
   }

   public void display() {
      if (head == null) {
         System.out.println("List is empty.");
         return;
      }

      Node<T> current = head;

      while (current != null) {
         System.out.println(current.data);
         current = current.next;
      }
   }

   public int size() {
      return size;
   }

   public boolean isEmpty() {
      return head == null;
   }

   public void clear() {
      head = null;
      size = 0;
   }
}