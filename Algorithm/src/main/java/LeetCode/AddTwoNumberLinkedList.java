package LeetCode;


/*You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order,
and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807.

Example 2:

Input: l1 = [0], l2 = [0]
Output: [0]

Example 3:

Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
Output: [8,9,9,9,0,0,0,1]

*/


class LinkedListNode {
      int val;
      LinkedListNode next;
      LinkedListNode() {}
      LinkedListNode(int val) { this.val = val; }
      LinkedListNode(int val, LinkedListNode next) { this.val = val; this.next = next; }
        public LinkedListNode getNext() {
            return next;
        }

        public void setNext(LinkedListNode next) {
            this.next = next;
        }

        public int getVal() {
            return val;
        }

        public void setVal(int val) {
            this.val = val;
        }
    }

public class AddTwoNumberLinkedList {

    public static void main(String[] strArray){

        LinkedListNode list1 = new LinkedListNode(2);
        LinkedListNode node1 = new LinkedListNode(4);
        LinkedListNode node2 = new LinkedListNode(3);
        list1.setNext(node1);
        node1.setNext(node2);
        node2.setNext(null);

        LinkedListNode list2 = new LinkedListNode(5);
        LinkedListNode node3 = new LinkedListNode(6);
        LinkedListNode node4 = new LinkedListNode(4);
        list2.setNext(node3);
        node3.setNext(node4);
        node4.setNext(null);

        AddTwoNumberLinkedList addTwoNumberLinkedList = new AddTwoNumberLinkedList();
        addTwoNumberLinkedList.addTwoNumbers(list1, list2);

    }


    public LinkedListNode addTwoNumbers(LinkedListNode l1, LinkedListNode l2) {

        LinkedListNode list1 = l1;
        LinkedListNode list2 = l2;
        System.out.println(" Get Numbers");
        int number1 = getNumberFromList(l1);
        System.out.println(" First Number from List1 :: "+ number1);
        int number2 = getNumberFromList(l2);
        System.out.println(" Second Number from List2 :: "+ number2);
        int summation = number1 + number2;
        System.out.println(" Summation :: " + summation);
        LinkedListNode resultNode = numberToList(summation);
        printNode(resultNode);
        return resultNode;
    }

    private int getNumberFromList( LinkedListNode node){
        int num = 0;
        int numTen =1;
        while (node !=null){
            num = num + ((int) node.getVal()  * numTen);
            numTen *= 10;
            node = node.getNext();
        }
        return  num;
    }


    private LinkedListNode numberToList(int number){
        int num = number;
        int value = 0;
        LinkedListNode startNode = null;
        LinkedListNode runNode = null;
        LinkedListNode tempNode = null;
        if( num > 0 ) {
            value = num %10;
            num = num / 10;
            startNode = new LinkedListNode(value, null);
            runNode =  startNode;
            while ( num > 0 ) {
                value = num %10;
                num = num / 10;
                tempNode = new LinkedListNode(value, null);
                runNode.setNext(tempNode);
                runNode = runNode.getNext();
            }
        } else {
            startNode = new LinkedListNode( 0 , null);
        }
        return startNode;
    }

    private void printNode(LinkedListNode startNode){
        LinkedListNode runNode = startNode;
        System.out.println("Node :: ");
        while(runNode != null){
            System.out.println( (int) runNode.getVal());
            runNode = runNode.getNext();
        }

    }

}
