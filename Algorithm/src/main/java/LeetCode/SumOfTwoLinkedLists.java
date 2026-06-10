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




class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class SumOfTwoLinkedLists {



    public static void main(String[] args){
        ListNode list1 = new ListNode(2);
        ListNode node1 = new ListNode(4);
        ListNode node2 = new ListNode(3);
        list1.next = node1;
        node1.next = node2;
        node2.next = null;

        ListNode list2 = new ListNode(5);
        ListNode node3 = new ListNode(6);
        ListNode node4 = new ListNode(9);
        ListNode node5 = new ListNode(9);
        list2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = null;

        SumOfTwoLinkedLists addTwoNumberListNode = new SumOfTwoLinkedLists();
        addTwoNumberListNode.addTwoNumbers(list1, list2);
    }


    public ListNode addTwoNumbers(ListNode list1, ListNode list2) {
        int carry = 0, sum = 0;
        ListNode resultHeadNode = new ListNode() ;
        ListNode iteratorNode = resultHeadNode;
        ListNode tempNode = null, runnerNode= null;

        if( list1 != null && list2  != null) {
            sum = carry + (int) list1.val + (int) list2.val;
            carry = (sum>0)?sum /10:0;
            sum = (sum > 9)?sum%10:sum;
            iteratorNode.val = sum;
            iteratorNode.next = null;
            list1 = list1.next;
            list2 = list2.next;

            while ( list1 != null && list2 != null){
                sum = carry + (int) list1.val + (int) list2.val;
                carry = (sum>0)?sum /10:0;
                sum = (sum > 9)?sum%10:sum;
                tempNode = new ListNode(sum,null);
                iteratorNode.next = tempNode;
                iteratorNode = iteratorNode.next;
                list1 = list1.next;
                list2 = list2.next;
            }
        } else {
            return null;
        }
       if(list1 != null){
            runnerNode =  list1;
        } else if( list2 != null){
            runnerNode = list2;
        }
        while (runnerNode != null){
            sum = carry + (int) runnerNode.val ;
            carry = (sum>0)?sum /10:0;
            sum = (sum > 9)?sum%10:sum;
            tempNode = new ListNode(sum,null);
            iteratorNode.next = tempNode;
            iteratorNode = iteratorNode.next;
            runnerNode = runnerNode.next;
        }
        if( carry > 0 ){
            tempNode = new ListNode(carry,null);
            iteratorNode.next = tempNode;
        }
        printNode(resultHeadNode);
        return resultHeadNode;

    }



    private void printNode(ListNode startNode){
        ListNode runNode = startNode;
        System.out.println("Node :: ");
        while(runNode != null){
            System.out.println( (int) runNode.val);
            runNode = runNode.next;
        }

    }



}
