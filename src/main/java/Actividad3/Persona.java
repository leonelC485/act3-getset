package Actividad3;

public class Persona {
	String nombre;
	String apellido;
	int DNI;
	int edad;
	boolean casado = true;

	public void estaCasado() {

	}

	public Persona() {
	}

	public Persona(String nombre, String apellido, int DNI, int edad, boolean casado) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.DNI = DNI;
		this.edad = edad;
		this.casado = casado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int DNI) {
		this.DNI = DNI;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean getcasado() {
		return casado;
	}

	public void setcasado(boolean casado) {
		this.casado = casado;
	}

	public String Datos() {
		return "nombre: " + nombre + ",\napellido: " + apellido + ", \nDNI: " + DNI + ",\nedad: " + edad + "\ncasado: "
				+ casado;
	}

	public void mostrarDatos() {
		System.out.println(Datos());
	}

}
