package LinkedList;

import java.util.LinkedList;

public class SinglyLinkedList {

	private Node headPtr;

	private class Node {
		String element;
		Node nextPointer;

		public String getElement() {
			return element;
		}

		public void setElement(String element) {
			this.element = element;
		}

		public Node getnextPointer() {
			return nextPointer;
		}

		public void setnextPointer(Node nextPointer) {
			this.nextPointer = nextPointer;
		}

	}

	public void addFirstElement(String element){
		if( headPtr != null) {
			throw new RuntimeException(" Linked List already have first element");
		}
		headPtr = new Node();
		headPtr.setElement(element);
		headPtr.setnextPointer(null);
		System.out.println("First Element :: " + element+ " is added Successfully");
	}

	public void addElement(String element) {
		Node currentPtr, nextPtr;
		if( headPtr == null) {
			throw new RuntimeException(" Something happened to the Linked List ");
		}
		currentPtr = headPtr;
		nextPtr = headPtr.nextPointer;
		while( nextPtr != null) {
			currentPtr = nextPtr;
			nextPtr = nextPtr.getnextPointer();
		}
		Node newPtr = new Node();
		newPtr.setElement(element);
		newPtr.setnextPointer(null);
		currentPtr.setnextPointer(newPtr);
		System.out.println("Element :: " + element+ " is added Successfully");
	}

	public void removeElement(String element) {
		Node runningPtr,afterPtr,beforePtr;
		
		// remove an element at head
		if(headPtr.getElement().equals(element)){
			headPtr = headPtr.getnextPointer();
			System.out.println("Element :: "+ element + " at Head is removed Successfully");
		}
		else{
			beforePtr = headPtr; 
			runningPtr = headPtr.getnextPointer();
		    while(runningPtr!= null){
		    	if(runningPtr.getElement().equals(element)){
		    		//Removing Last element
		    		if(runningPtr.getnextPointer() == null){
		    			beforePtr.setnextPointer(null);
						System.out.println("Element :: "+ element + " at Last is removed Successfully");
		    			break;
		    		}
		    		else { // middle elemnt
		   		    	beforePtr.setnextPointer(runningPtr.getnextPointer());
						System.out.println("Element :: "+ element + " at Middle is removed Successfully");
		   		    	break;
		    		}	
				 }
		    	else{
		    		beforePtr = runningPtr;
		    		runningPtr = runningPtr.getnextPointer();
		    	}
			 }
		}
	}
	
	
	public void displayElments(){
		
		Node runningPtr = headPtr;
		System.out.println("Linked List Elements");
		while(runningPtr != null){
			System.out.println(runningPtr.getElement());
			runningPtr = runningPtr.getnextPointer();
		}	
	}
	
	
	public static void main(String arg[]) {

		SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
		// Adding elements
		singlyLinkedList.addFirstElement("senthil");
		singlyLinkedList.addElement("kumar");
		singlyLinkedList.addElement("Lakshman");
		singlyLinkedList.addElement("Saravana");
		singlyLinkedList.addElement("Kavi");
		singlyLinkedList.addElement("Udhay");
		singlyLinkedList.addElement("prdeep");
		singlyLinkedList.displayElments();
		singlyLinkedList.removeElement("senthil");
		singlyLinkedList.displayElments();
		singlyLinkedList.removeElement("Saravana");
		singlyLinkedList.displayElments();
		singlyLinkedList.removeElement("prdeep");
		singlyLinkedList.displayElments();	
	}

}
