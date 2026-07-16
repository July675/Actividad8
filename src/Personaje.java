public class Personaje {

	protected String nombre;
	private int nivel;
	private int hp;
	private int ataque;

	public Personaje(String nombre, int nivel, int hp, int ataque) {
		super();
		this.nombre = nombre;
		this.nivel = nivel;
		this.hp = hp;
		this.ataque = ataque;
	}

	 public void mostrarInfo() {
	        System.out.println("Nombre: " + nombre);
	        System.out.println("Nivel: " + nivel);
	        System.out.println("HP: " + hp);
	        System.out.println("Ataque: " + ataque);
	    }

	public void subirNivel() {
		System.out.println("!! "+nombre+ " entreno y mejoro !!");
		nivel = nivel+1;
		hp = hp+10;
		ataque = ataque+5;
	}

	public void recibirDanio(int cantidad) {
		if (cantidad < hp) {
			hp = hp-cantidad;
		} else {
			hp = 0;
		}
	}

	public boolean estaVivo() {
		boolean vivo;

		if (hp > 0) {
			vivo = true;
			System.out.println(nombre+ " sigue vivo!!");
		} else {
			vivo = false;
			System.out.println(nombre+ " esta muerto...");
		}

		return vivo;
	}

	protected int getAtaque() {
		return ataque;
	}

	
}
