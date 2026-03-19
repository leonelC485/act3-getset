package Actividad3;

public class Main {
	public static void main(String[] args) {
		Persona chaval1 = new Persona("Leonel", "Castro", 48856682, 17, false);

		chaval1.mostrarDatos();
		chaval1.estaCasado();

		Persona chaval2 = new Persona();

		chaval2.setNombre("Thiago");
		chaval2.setApellido("Lafuente");
		chaval2.setDNI(17343345);
		chaval2.setEdad(17);
		chaval2.setcasado(true);

		System.out.println("-------------------------------------");
		System.out.println("Nombre: " + chaval2.getNombre());
		System.out.println("Apellido: " + chaval2.getApellido());
		System.out.println("DNI: " + chaval2.getDNI());
		System.out.println("Edad: " + chaval2.getEdad());
		System.out.println("Casado: " + chaval2.getcasado());
		chaval2.estaCasado();

	}
}
