public class ABB<T extends Comparable> {
		
		/*IREP : Es un AB y además para todo nodo N del árbol se cumple:
		 * 	- Todos los valores de los nodos no null que cuelgan de N.getIzq() son menores o iguales que N.getInfo()
		 * 	- Todos los valores de los nodos no null que cuelgan de N.getDer() son mayores que N.getInfo()
		*/

		protected Nodo<T> raiz;

		
		public ABB() {
			this.raiz=null;
		}
		
		public void insertar(T elem) {
			this.raiz = insertarABB(this.raiz, elem);
		}

		private Nodo<T> insertarABB(Nodo<T> actual, T elem){
			Nodo<T> nuevo= new Nodo<T>(elem);
			if (actual==null)
				return nuevo;
			if (actual.compareTo(nuevo)>0)
				actual.setIzq(insertarABB(actual.getIzq(), elem));
			else if (actual.compareTo(nuevo)<0)
				actual.setDer(insertarABB(actual.getDer(), elem));
			/* 
			 * Es el insertar clásico, pero tenemos que tener en cuenta que el "elem" ahora es del tipo T
			 * por lo que no podemos usar "<" ni ">" tenemos que usar el compareTo, que como elem va a ser del tipo
			 * persona deberia estar implementado ahí (vean documentación de java importante en persona)
			 * 
			 * */
			return actual;
		}
		
		//falta toString de árbol, lo podemos llegar a necesitar... ;)
}
