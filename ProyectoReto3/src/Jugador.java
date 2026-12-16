
public class Jugador {
	String nombre;
	int vitalidad, ataque, defensa, vitalidadMax, pociones, nivel, exp, expSiguiente;
	
	Jugador(){
		
	}

	public Jugador(String nombre, int vitalidad, int ataque, int defensa, int vitalidadMax, int pociones, int nivel,
			int exp, int expSiguiente) {
		this.nombre = nombre;
		this.vitalidad = vitalidad;
		this.ataque = ataque;
		this.defensa = defensa;
		this.vitalidadMax = vitalidadMax;
		this.pociones = pociones;
		this.nivel = nivel;
		this.exp = exp;
		this.expSiguiente = expSiguiente;
	}


	public String getNombre() {
		return nombre;
	}

	public int getVitalidad() {
		return vitalidad;
	}

	public int getAtaque() {
		return ataque;
	}

	public int getDefensa() {
		return defensa;
	}

	public int getVitalidadMax() {
		return vitalidadMax;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setVitalidad(int vitalidad) {
		this.vitalidad = vitalidad;
		if (this.getVitalidad() > this.getVitalidadMax()) {
			this.setVitalidadMax(this.getVitalidad());
		}
	}

	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}

	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}

	public void setVitalidadMax(int vitalidadMax) {
		this.vitalidadMax = vitalidadMax;
	}
	
	public int getPociones() {
		return pociones;
	}

	public int getNivel() {
		return nivel;
	}

	public int getExp() {
		return exp;
	}

	public int getExpSiguiente() {
		return expSiguiente;
	}

	public void setPociones(int pociones) {
		this.pociones = pociones;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

	public void setExpSiguiente(int expSiguiente) {
		this.expSiguiente = expSiguiente;
	}

	void atacar(Enemigo e) {
		int daño=this.getAtaque()-e.getDefensa();
		e.setVitalidad(e.getVitalidad()-daño);
	}
	void curarse() {
		this.setPociones(this.getPociones()-1);
		this.setVitalidad(this.getVitalidad()+100);
	}
	
	void defenderse(Enemigo e) {
		int daño= (e.getAtaque()-this.getDefensa())/2;
		this.setVitalidad(this.getVitalidad()-daño);
		this.setPociones(this.getPociones()+1);
	}
	
	boolean estaVivo(){
		if (this.getVitalidad()>0) {
			return true;
		} else {
			return false;
		}
	}
}
