package AllDataStructures;

class Node<T> {
   T data;
   Node<T> next;

   Node() {
      this.data = null;
      this.next = null;
    }

   Node(T data) {
      this.data = data;
      this.next = null;
   }
}

class LinkedList<T> {
   Node<T> head;
   int size;

   LinkedList() {
      head = null;
      size = 0;
   }

   LinkedList(T data) {
      head = new Node<>(data);
      size = 1;
   }

   void add(T data) {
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

   void addFirst(T data) {
      Node<T> newNode = new Node<>(data);
   
      newNode.next = head;
      head = newNode;

      size++;
   }

   void removeFirst() {
      if (head == null) {
         System.out.println("List is empty.");
         return;
      }

      head = head.next;
      size--;
   }

   void removeLast() {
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

   T get(int index) {
      if (index < 0 || index >= size) {
         throw new IndexOutOfBoundsException("Invalid index.");
      }

      Node<T> current = head;

      for (int i = 0; i < index; i++) {
         current = current.next;
      }

      return current.data;
   }

   boolean contains(T data) {
      Node<T> current = head;

      while (current != null) {
         if (current.data.equals(data)) {
            return true;
         }

         current = current.next;
      }

      return false;
   }

   void display() {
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

   int size() {
      return size;
   }

   boolean isEmpty() {
      return head == null;
   }

   void clear() {
      head = null;
      size = 0;
   }
}