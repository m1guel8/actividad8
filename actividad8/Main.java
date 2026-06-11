package actividad8;

import actividad8.libro;

public class Main {

	public static void main(String[] args) {
		libro libro1 = new libro();
		libro1.setAutor("Milei");
		libro1.setEjemplares(4);
		libro1.setIsbn(8321);
		libro1.setNombre("Como estar gaga");
		libro1.devolucion(libro1.getEjemplares());
		libro1.devolucion(libro1.getEjemplares());
		libro1.prestamo(libro1.getEjemplares());
		System.out.println(libro1.toString());

		libro libro2 = new libro("El principito", "Meillure", 4123, 4);
		libro2.prestamo(libro2.getEjemplares());
		libro2.prestamo(libro2.getEjemplares());
		libro2.devolucion(libro2.getEjemplares());
		System.out.println(libro2.toString());

		libro libro3 = new libro(libro2);
        libro3.prestamo(libro3.getEjemplares());
        libro3.prestamo(libro3.getEjemplares());
        libro3.prestamo(libro3.getEjemplares());
        libro3.devolucion(libro3.getEjemplares());
        libro3.setAutor("Luquitas");
        System.out.println(libro3.toString());
        
        libro libro4 = new libro();
        libro4.setAutor("Borges");
        libro4.setEjemplares(6);
        libro4.setIsbn(5555);
        libro4.setNombre("Ficciones");
        libro4.prestamo(libro4.getEjemplares());
        libro4.devolucion(libro4.getEjemplares());
        System.out.println(libro4.toString());


        libro libro5 = new libro("1984", "Orwell", 9999, 5);
        libro5.prestamo(libro5.getEjemplares());
        libro5.devolucion(libro5.getEjemplares());
        libro5.devolucion(libro5.getEjemplares());
        libro5.setAutor("George Orwell");
        System.out.println(libro5.toString());

        libro libro6 = new libro(libro1);
        libro6.prestamo(libro6.getEjemplares());
        libro6.prestamo(libro6.getEjemplares());
        libro6.setNombre("Copia de libro1");

        libro libro7 = new libro(libro4);
        libro7.devolucion(libro7.getEjemplares());
        libro7.prestamo(libro7.getEjemplares());

	}

}
