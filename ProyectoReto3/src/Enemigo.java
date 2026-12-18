import java.util.Random;

import javax.swing.JOptionPane;

public class Enemigo {
	String nombre;
	int vitalidad, ataque, defensa, probCritico;
	Random azar = new Random();
	
	Enemigo(){
		
	}

	public Enemigo(String nombre, int vitalidad, int ataque, int defensa, int probCritico) {
		this.nombre = nombre;
		this.vitalidad = vitalidad;
		this.ataque = ataque;
		this.defensa = defensa;
		this.probCritico = probCritico;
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

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setVitalidad(int vitalidad) {
		this.vitalidad = vitalidad;
	}

	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}

	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}
	
	public int getProbCritico() {
		return probCritico;
	}

	public void setProbCritico(int probCritico) {
		this.probCritico = probCritico;
	}

	boolean atacar(Jugador j) {
		int azarDaño = azar.nextInt(1, 101);
		int daño=0;
		boolean probCritico=false;
		if (estaVivo()) {
			daño=this.getAtaque()-j.getDefensa();
			if (azarDaño<=this.getProbCritico()) {
				daño*=2;
				probCritico=true;
			}
			j.setVitalidad(j.getVitalidad()-daño);
		}
		return probCritico;
	}

	boolean estaVivo(){
		if (this.getVitalidad()>0) {
			return true;
		} else {
			return false;
		}
	}
}
