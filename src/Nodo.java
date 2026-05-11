public class Nodo<T extends Comparable>{

	private T info;
	private Nodo<T> izq;
	private Nodo<T> der;
	
public Nodo (T dato){
	this.info = dato;
	this.izq = null;
	this.izq = null;
}

public void setInfo(T info){
	this.info = info;
}

public void setIzq(Nodo<T> nodo){
	this.izq = nodo;
}

public void setDer(Nodo<T> nodo){
	this.der = nodo;
}

public T getInfo(){
	return this.info;
}

public Nodo<T> getIzq(){
	return this.izq;
}

public Nodo<T> getDer(){
	return this.der;
}

@Override
public String toString(){
	return String.valueOf(this.info);
}
public int compareTo(Object o) {
	if (o==null)
		return 1;
	else {
		if (o instanceof Nodo) {
			Nodo<T> aux= (Nodo<T>) o;
			return info.compareTo(aux.info);
			}
		}
		return 0;	
	}
	
}
