package BinaryTree;

public class BinarySearchTree {

	private class Node {
		Node left;
		int element;
		Node right;

		public Node(int element){
			this.setElement(element);
			this.setLeft(null);
		  	this.setRight(null);
		}
		
		public Node getLeft() {
			return left;
		}

		public void setLeft(Node left) {
			this.left = left;
		}

		public int getElement() {
			return element;
		}

		public void setElement(int element) {
			this.element = element;
		}

		public Node getRight() {
			return right;
		}

		public void setRight(Node right) {
			this.right = right;
		}

	}

	Node treeHeader;

	public void insertElement(int element ){
	
		//Adding Root element of a tree
		if(treeHeader == null){
			treeHeader = new Node(element);
			System.out.println(element+" is added at Root");
		}
		else{	
			  Node dummyNode = treeHeader;
		 	  while(dummyNode!= null){
		 		  if(element  > dummyNode.getElement()){
		 			  	if(dummyNode.getRight() != null)
		 			  		dummyNode = dummyNode.getRight();
		 			  	else{
		 			  		  Node tempNode = new Node(element);
		 			  		  dummyNode.setRight(tempNode);
		 			  		  System.out.println(element+" is added at right");
		 			  		  break;
		 			  		} 
		 		  }else	if(element < dummyNode.getElement()){
		 			  			if(dummyNode.getLeft() != null)
		 			  				dummyNode = dummyNode.getLeft();
		 			  			else{
		 			  					Node tempNode = new Node(element);
		 			  					dummyNode.setLeft(tempNode);
		 			  					System.out.println(element+" is added at left");
		 			  					break;
		 			  				}
		 			 		}else{ 
		 			 				System.out.println("Then Number is duplicate");
		 			 				break;
		 			 		}
		 	  		}
		 	  }
	}
	
	
	public void searchElement(int element){
	 Node dummyNode = treeHeader;
	 
	 while(dummyNode!= null){
		 if(element  > dummyNode.getElement() )
			 dummyNode = dummyNode.getRight();
		 else
			 if(element < dummyNode.getElement())
				 dummyNode = dummyNode.getLeft();
			 else 
				 System.out.println(element+" is found");
		 
	 		}
	 }
		
	public static void main(String arg[]){
		
		BinarySearchTree bst = new BinarySearchTree();
		bst.insertElement(17);
		bst.insertElement(15);
		bst.insertElement(22);
		bst.insertElement(10);
		bst.insertElement(20);
		bst.insertElement(8);
		bst.insertElement(12);
		bst.insertElement(34);
		bst.insertElement(16);
		
		
		
		
	}
		
		
	
}
