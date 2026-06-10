package LinkedList;



public class FindingCycleinLinkedList {
	
	
	 class Node {
		String element;
		Node pointer;

		public String getElement() {
			return element;
		}

		public void setElement(String element) {
			this.element = element;
		}

		public Node getPointer() {
			return pointer;
		}

		public void setPointer(Node pointer) {
			this.pointer = pointer;
		}

	}
	
	
	
	
	public static void main(String arg[]){
		
		FindingCycleinLinkedList ob = new FindingCycleinLinkedList();
		Node node1Ob = ob.new Node();
		System.out.println("node address is "+ node1Ob);
		Integer hashCode = new Integer(node1Ob.hashCode());  
		System.out.println("node address is "+ node1Ob.hashCode());
		Node node2Ob = ob.new Node();
		System.out.println("node address is "+ node2Ob);
		System.out.println("node address is "+ node2Ob.hashCode());
		Node node3Ob = ob.new Node();
		System.out.println("node address is "+ node3Ob);
		System.out.println("node address is "+ node3Ob.hashCode());


		
		
	}
	
	

}
