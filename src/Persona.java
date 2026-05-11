public class Persona implements Comparable{

	private String nombre;
	private int dni;
	private int celular;
	
	public Persona(String nombre, int dni, int celular){
		this.nombre = nombre;
		this.dni = dni;
		this.celular = celular;		
	}
	
	@Override
	public int compareTo(Object o) {
	if (o==null)
		return 1;
	else
		if (o instanceof Persona)
		{
			Persona aux=(Persona)o;
		/****
		 * Esto es si queremos comparar por DNI
		 * Tenemos que armar el compareTo nosotros
			
			if (dni>aux.dni)
				return 1;
			else
				if (dni==aux.dni)
					return 0;
				else
					return -1;
			 */
			/*
			 *  ATENCION
			 *  Estamos delegando al compareTo de string, esto está perfecto
			 *  pero cuando lo usemos tengamos en cuenta lo que dice la documentación
			 *  
			 *  https://docs.oracle.com/javase/9/docs/api/java/lang/String.html#compareTo-java.lang.String-
			 *  
			 *  
			 */

			return nombre.compareTo(aux.nombre);
		}	
		return 0;
	}
	@Override
	public String toString() {
		String res = "< "+this.nombre+","+this.celular+">";
		return res;
	}
	
	}
	

