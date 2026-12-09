////class Node {
////    int data;
////    Node next;
////
////    Node(int data) {
////        this.data = data;
////    }
////
////
//////
//////           static class ll {
//////               Node head = null;
//////               Node tail = null;
//////               int size = 0;
//////
//////               void insertAtEnd(int val) {
//////                   Node temp = new Node(val);
//////
//////                   if (head == null) {
//////                       head = temp;
//////                   } else {
//////                       tail.next = temp;
//////                   }
//////                   tail = temp;
//////
//////                   size++;
//////
//////
//////               }
//////
//////               void insertAtBegin(int v){
//////                   Node temp = new Node(v);
//////
//////                   if (head==null){
//////                       head=tail=temp;
//////                   }else {
//////                       temp.next=head;
//////                   }
//////                   head=temp;
//////
//////                   size++;
//////               }
////
//////               int insertAtPos(int idx){
//////
//////                   Node temp = head;
//////
//////                   for (int i=0; i<idx; i++){
//////                       temp=temp.next;
//////                   }
//////                   return temp.data;
//////
//////               }
////
////
//////            void insertAtEnd(Node head, int val){
//////                   Node temp = new Node(val);
//////
////
////    /// /                   temp=head;
//////
//////                   if (head==null){
//////                       head=temp;
//////                   }else {
//////                       tail.next=temp;
//////                   }
//////
//////                   temp=head;
//////                   size++;
//////
//////            }
////
//////            void insertAtPos(int idx, int val){
//////                Node t = new Node(val);
//////                Node temp = head;
//////
//////                for (int i=0; i<=idx-1; i++) {
//////                    temp = temp.next;
//////                }
//////                    t.next=temp.next;
//////                    temp.next=t;
//////                    size++;
//////                }
//////
//////
//////
//////
//////            int getIndex(int idx){
//////                   Node temp =head;
//////
//////                   for (int i=0; i<idx; i++){
//////                       temp=temp.next;
//////                   }
//////                   return temp.data;
//////            }
////
////    void DisplayData() {
////        Node temp = this;
////
////        while (temp != null) {
////            System.out.print(temp.data + " ");
////            temp = temp.next;
////        }
////        System.out.println();
////
////    }
////
//////}
////    public static void main(String[] args) {
////       ll l1 = new ll();
////
////       l1.insertAtEnd(1);
////        l1.insertAtEnd(2);
////        l1.insertAtEnd(3);
////        l1.DisplayData();
////
////        l1.insertAtEnd(4);
////        l1.DisplayData();
////
////
////        l1.insertAtBegin(0);
////        l1.DisplayData();
////
////        l1.insertAtPos(3, 200);
////        l1.DisplayData();
////
////        System.out.println(l1.size);
////
////
////
////
////
////
////
////
////
////    }
////}
//
//class Node {
//    int data;
//    Node next;
//
//    Node(int data) {
//        this.data = data;
//
//    }
//
//    static class ll {
//        Node head = null;
//        Node tail = null;
//
//
//        void insertAtEnd(int val) {
//            Node temp = new Node(val);
//
//            if (head == null) {
//                head = temp;
//            } else {
//                tail.next = temp;
//            }
//            tail = temp;
//        }
//
//        void deleteAtIndex(int idx) {
//            Node temp = head;
//
//            if (idx == 0) {
//                head = temp.next;
//
//
//                for (int i = 0; i < idx - 1; i++) {
//                    temp = temp.next;
//                }
//                temp.next = temp.next.next;
//            }
//        }
////        void insertAtEnd(Node head, int v){
////            Node temp = new Node(v);
////            Node t = head;
////
////            if (head==null){
////                this.head=temp;
////                return;
////            }
////
////            while (t.next!=null){
////                t=t.next;
////            }
////            t.next=temp;
////        }
//
//
//        void display() {
//            Node temp = head;
//
//            while (temp != null) {
//                System.out.print(temp.data + " ");
//                temp = temp.next;
//            }
//        }
//    }
//
//        public static void main(String[] args) {
//            ll l1 = new ll();
//
//            l1.insertAtEnd( 2);
//            l1.insertAtEnd( 3);
//            l1.insertAtEnd(4);
//
//
//            l1.deleteAtIndex(0);
//            l1.display();
////            System.out.println(l1.head);
//        }
//    }
//
//
//
//
////        a.display(a);
//
//
//
//
//
