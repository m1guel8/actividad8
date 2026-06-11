package actividad8;

import actividad8.manga;

public class manga extends libro //extends MaterialDigital
    {
	//Solo puede heredar una clase por ende esta no puede heredarse a manga.
    int numTomo;
    String ilustrador;
    public manga() {

    }

	public manga(String nombre, String autor, int isbn, int ejemplares, int numTomo, String ilustrador) {
		super();
		this.numTomo = numTomo;
		this.ilustrador = ilustrador;
	}

	public int getNumTomo() {
		return numTomo;
	}

	public void setNumTomo(int numTomo) {
		this.numTomo = numTomo;
	}

	public String getIlustrador() {
		return ilustrador;
	}

	public void setIlustrador(String ilustrador) {
		this.ilustrador = ilustrador;
	}

}

