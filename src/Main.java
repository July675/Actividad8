public class Main {
	public static void main(String[] args) {
		Guerrero guerrero1 = new Guerrero("Sebas", 2, 50, 10, "super cuchillito");
		Guerrero guerrero2 = new Guerrero("Mariano", 3, 60, 15, "machete");

		System.out.println("--- PERSONAJE 1 ---");
		guerrero1.mostrarInfo();
		
		System.out.println("--- PERSONAJE 2 ---");
		guerrero2.mostrarInfo();

		
		guerrero1.atacar(guerrero2);

		System.out.println("Estado actual de " + guerrero2.nombre);
		guerrero2.mostrarInfo();

		guerrero1.subirNivel();
		
		System.out.println("Estado actual de " + guerrero1.nombre);
		guerrero1.mostrarInfo();
	}
}
