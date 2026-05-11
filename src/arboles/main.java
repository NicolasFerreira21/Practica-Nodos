package arboles;

public class main {

	public static void main(String[] args) {
		AB unAB = new AB();
		unAB.insertar(1);
		unAB.insertar(3);
		unAB.insertar(5);
		unAB.insertar(2);
		unAB.insertar(4);
		System.out.println("Un AB inorder");
		System.out.println(unAB.toString());
		
		ABB unABB = new ABB();
		unABB.insertar(4);
		unABB.insertar(2);
		unABB.insertar(8);
		unABB.insertar(1);
		unABB.insertar(3);
		unABB.insertar(7);
		unABB.insertar(9);
		unABB.insertar(6);
		unABB.insertar(5);
		System.out.println("Un ABB inorder");
		System.out.println(unABB.toString());

		ABB unABB2 = new ABB();
		unABB2.insertar(7);
		unABB2.insertar(5);
		unABB2.insertar(10);
		unABB2.insertar(4);
		unABB2.insertar(8);
		unABB2.insertar(22);
		
		System.out.println("Otro ABB inorder");
		System.out.println(unABB2.toString());
		
	}

}
