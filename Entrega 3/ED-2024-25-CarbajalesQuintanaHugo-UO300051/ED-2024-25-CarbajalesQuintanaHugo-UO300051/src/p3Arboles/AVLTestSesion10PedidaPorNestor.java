package p3Arboles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AVLTestSesion10PedidaPorNestor {

	@Test
	void removeAVLNodeSinHijos() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(101));
		System.out.println(tree);
		assertTrue(tree.removeNode(101));
		System.out.println(tree);
	}
	@Test
	void removeAVLNode1Hijos() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(10));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(30));
		System.out.println(tree);
		assertTrue(tree.removeNode(20));
		System.out.println(tree);
	}
	@Test
	void removeAVLNode2Hijos() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(10));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(8));
		assertTrue(tree.addNode(30));
		assertTrue(tree.addNode(15));
		System.out.println(tree);
		assertTrue(tree.removeNode(20));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrio2Y0() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(105));
		assertTrue(tree.addNode(70));
		assertTrue(tree.addNode(104));
		assertTrue(tree.addNode(107));
		System.out.println(tree);
		assertTrue(tree.removeNode(70));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrioMenos2Y0() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(103));
		assertTrue(tree.addNode(90));
		assertTrue(tree.addNode(80));
		assertTrue(tree.addNode(95));
		System.out.println(tree);
		assertTrue(tree.removeNode(103));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrio2Y1() { 
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(105));
		assertTrue(tree.addNode(90));
		assertTrue(tree.addNode(102));
		assertTrue(tree.addNode(80));
		assertTrue(tree.addNode(107));
		assertTrue(tree.addNode(106));
		assertTrue(tree.addNode(108));
		System.out.println(tree);
		assertTrue(tree.removeNode(80));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrio2YMenos1() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(150));
		assertTrue(tree.addNode(169));
		assertTrue(tree.addNode(147));
		assertTrue(tree.addNode(160));
		assertTrue(tree.addNode(170));
		assertTrue(tree.addNode(140));
		assertTrue(tree.addNode(148));
		assertTrue(tree.addNode(172));
		assertTrue(tree.addNode(157));
		assertTrue(tree.addNode(165));
		assertTrue(tree.addNode(130));
		assertTrue(tree.addNode(163));
		System.out.println(tree);
		assertTrue(tree.removeNode(160));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrioMenos2YMenos1() { 
		 AVLTree<Integer> tree = new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(150));
		assertTrue(tree.addNode(80));
		assertTrue(tree.addNode(82));
	    assertTrue(tree.addNode(130));
	    assertTrue(tree.addNode(160));
		assertTrue(tree.addNode(60));
		assertTrue(tree.addNode(50));
		System.out.println(tree);
		assertTrue(tree.removeNode(80));
	    System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrioMenos2Y1() { 
		 AVLTree<Integer> tree = new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(130));
		assertTrue(tree.addNode(150));
		assertTrue(tree.addNode(70));
	    assertTrue(tree.addNode(60));
	    assertTrue(tree.addNode(72));
		assertTrue(tree.addNode(120));
		assertTrue(tree.addNode(114));
		System.out.println(tree);
		assertTrue(tree.removeNode(150));
	    System.out.println(tree);
	}
	

}
