package actividad8;

import actividad8.libro;

public class libro {
	String nombre;
	String autor;
	int isbn;
	int ejemplares;

	public libro() {

	}

	public libro(String nombre, String autor, int isbn, int ejemplares) {
		super();
		this.nombre = nombre.toUpperCase();
		this.autor = autor;
		this.isbn = isbn; 
		this.ejemplares = ejemplares;
	}
	public libro(libro c) {
		this.nombre = c.nombre;
		this.autor = c.autor;
		this.isbn = c.isbn;
		this.ejemplares = c.ejemplares;
	}

	public boolean prestamo(int ejemplares) {
		if (ejemplares > 0) {
			this.ejemplares = ejemplares - 1;
			return true;
		}
		return false;
	}

	public boolean devolucion(int ejemplares) {
		this.ejemplares = ejemplares + 1;
		return true;
	}

	@Override
	public String toString() {
		return "libro [nombre=" + nombre + ", autor=" + autor + ", isbn=" + isbn + ", ejemplares=" + ejemplares + "]";
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getIsbn() {
		return isbn;
	}

	public void setIsbn(int isbn) {
		this.isbn = isbn;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

}
