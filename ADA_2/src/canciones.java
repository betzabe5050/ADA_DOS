import javax.swing.ImageIcon;

public class canciones {
	private String nombreCan;
	private String letra;
	private ImageIcon imagen;
	private int reproducciones;
	
	public canciones(String nombreCan, String letra, ImageIcon imagen) {
		super();
		this.nombreCan = nombreCan;
		this.letra = letra;
		this.imagen = imagen;
		this.reproducciones = 0;
	}

	public String getNombreCan() {
		return nombreCan;
	}

	public void setNombreCan(String nombreCan) {
		this.nombreCan = nombreCan;
	}

	public String getLetra() {
		return letra;
	}

	public void setLetra(String letra) {
		this.letra = letra;
	}
	
	public ImageIcon getImagenCan() {
		return imagen;
	}
	
	public int getReproducciones() {
		return reproducciones;
	}

	public void setReproducciones(int reproducciones) {
		this.reproducciones = reproducciones;
	}

	public void aumentarReproducciones() {
	    this.reproducciones++;
	}
	 @Override
	    public String toString() {
	        return nombreCan + " " + letra;
	    }
	
	
	
	

}
