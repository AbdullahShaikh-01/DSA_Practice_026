class Node{
    int data;
    Node next;
    Node prev;

    Node(int data){
        this.data=data;
    }

//    class ll
//    void insertAtBeg(int val){
//        Node temp = new Node(val);
//        while (!=null){
//            he
//        }
//    }

   static class DLL {
       Node head = null;
       Node tail = null;


//        void displayRandom(Node random) {
//            Node temp = random;
//
//            while (temp.prev != null) {
//                temp = temp.prev;
//            }
//
//            while (temp != null) {
//                System.out.print(temp.data + " ");
//                temp = temp.next;
//            }
//        }

       void insertAtEnd(int val) {
           Node temp = new Node(val);

           if (head == null) {
               head = temp;
           } else {
               tail.next = temp;
               temp.prev=tail;
           }
           tail = temp;
       }

       void insertAtBegin(int val){
           Node temp = new Node(val);

           if (head==null) {
                head = tail = null;
           }
               else{
                   temp.next=head;
                   head.prev=temp;
                   head=temp;

               }
           }



       void displayDataRe() {
           Node temp = tail;
           while (temp != null) {
               System.out.print(temp.data + " ");
               temp = temp.prev;
           }
           System.out.println();
       }

       void displayData() {
           Node temp = head;
           while (temp != null) {
               System.out.print(temp.data + " ");
               temp = temp.next;
           }
           System.out.println();
       }
   }
    public static void main(String[] args) {
//        Node a = new Node(4);
//        Node b = new Node(10);
//        Node c = new Node(2);
//        Node d = new Node(99);
//        Node e = new Node(13);
//
//
//        a.prev=null;
//        a.next=b;
//        b.prev=a;
//        b.next=c;
//        c.prev=b;
//        c.next=d;
//        d.prev=c;
//        d.next=e;
//        e.prev=d;
//        e.next=null;

//        a.displayData(a);
//        a.displayDataRe(e);

//        a.displayRandom(d);

        DLL dl = new DLL();

        dl.insertAtEnd(1);
        dl.insertAtEnd(2);
        dl.insertAtEnd(3);
        dl.insertAtEnd(4);

        dl.displayData();
        dl.displayDataRe();

        System.out.println();


        dl.insertAtBegin(100);


        dl.displayData();
        dl.displayDataRe();





    }
}