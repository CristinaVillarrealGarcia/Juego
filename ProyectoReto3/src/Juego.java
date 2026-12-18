import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

//He puesto que no se pueda cerrar la ventana hasta ganar o perder varias veces, y he cambiado la probabilidad del golpe crítico para que el juego se pueda ganar.
public class Juego {
	private JFrame frmJuego;
	JTextArea txtrEstadisticas;
	JButton btnCurarse;
	JLabel lblEnemigo;
	final int MAX_DERROTAS = 3;
	int numEnemigo = 1, intentos = 0, derrotas = 0;
	boolean juegoTerminado = false;
	Random azar = new Random();
	int azarAtaque2 = azar.nextInt(51, 101), azarDefensa2 = azar.nextInt(1, 51);
	int azarAtaque1 = azar.nextInt(51, 101), azarDefensa1 = azar.nextInt(1, 51);
	Jugador j = new Jugador("", 500, azarAtaque1, azarDefensa1, 500, 3, 0, 0, 100);
	Enemigo en = new Enemigo("", 500, azarAtaque2, azarDefensa2, 10);

	public int getNumEnemigo() {
		return numEnemigo;
	}

	public int getIntentos() {
		return intentos;
	}

	public void setNumEnemigo(int numEnemigo) {
		this.numEnemigo = numEnemigo;
	}

	public void setIntentos(int intentos) {
		this.intentos = intentos;
	}

	public int getDerrotas() {
		return derrotas;
	}

	public void setDerrotas(int derrotas) {
		this.derrotas = derrotas;
	}

	void actualizarEstadisticas(Jugador j, Enemigo en) {
		txtrEstadisticas.setText(
				"Nivel: " + j.getNivel() + "\n" + "EXP: " + j.getExp() + "\n" + "Vida Jugador: " + j.getVitalidad()
						+ "\n" + "Vida Enemigo: " + en.getVitalidad() + "\n" + "Ataque Jugador: " + j.getAtaque() + "\n"
						+ "Defensa Jugador: " + j.getDefensa() + "\n" + "Ataque Enemigo: " + en.getAtaque() + "\n"
						+ "Defensa Enemigo: " + en.getDefensa() + "\n" + "Pociones: " + j.getPociones());
		lblEnemigo.setText("Enemigo "+this.getNumEnemigo());
	}

	void ganarExp(Jugador j) {
		j.setExp(j.getExp() + (10 * this.getIntentos()));
		while (j.getExp() >= j.getExpSiguiente()) {
			j.setExp(j.getExp() - j.getExpSiguiente());
			j.setNivel(j.getNivel() + 1);
			j.setExpSiguiente(j.getExpSiguiente() + 50);
			int azarSubirNivel = azar.nextInt(1, 5);
			switch (azarSubirNivel) {
			case 1:
				j.setAtaque(j.getAtaque() * 2);
				JOptionPane.showMessageDialog(frmJuego, "¡HAS SUBIDO DE NIVEL! Estas en el nivel " + j.getNivel()
						+ " y acabas de ganar que tu ataque se duplique, ahora tu ataque es " + j.getAtaque());
				break;
			case 2:
				j.setDefensa(j.getDefensa() * 2);
				if (j.getDefensa() > 50) {
					j.setDefensa(50);
				}
				JOptionPane.showMessageDialog(frmJuego, "¡HAS SUBIDO DE NIVEL! Estas en el nivel " + j.getNivel()
						+ " y acabas de ganar que tu defensa se duplique, ahora tu defensa es " + j.getDefensa());
				break;
			case 3:
				j.setVitalidad(j.getVitalidadMax());
				JOptionPane.showMessageDialog(frmJuego, "¡HAS SUBIDO DE NIVEL! Estas en el nivel " + j.getNivel()
						+ " y acabas de ganar que tu vitalidad se regenere, ahora tu vitalidad es " + j.getVitalidad());
				break;
			case 4:
				j.setPociones(j.getPociones() + 1);
				JOptionPane.showMessageDialog(frmJuego, "¡HAS SUBIDO DE NIVEL! Estas en el nivel " + j.getNivel()
						+ " y acabas de ganar una poción extra, ahora tus pociones son " + j.getPociones());
				break;
			}
		}
	}

	void crearEnemigo(Enemigo en, int numEnemigo) {
		this.setNumEnemigo(getNumEnemigo() + 1);
		int azarAtaque2 = azar.nextInt(51, 101);
		int azarDefensa2 = azar.nextInt(1, 51);
		en.setAtaque(azarAtaque2);
		en.setDefensa(azarDefensa2);
		en.setNombre("Enemigo " + this.getNumEnemigo());
		if (numEnemigo == 10) {
			en.setVitalidad(2000);
			en.setProbCritico(20);
		} else {
			en.setVitalidad(500);
			en.setProbCritico(10);
		}
		this.setIntentos(0);
	}

	void acabarTurno(Enemigo en, Jugador j) {
		this.setIntentos(getIntentos() + 1);
		if (en.estaVivo()) {
			boolean critico = en.atacar(j);
			if (critico) {
				JOptionPane.showMessageDialog(frmJuego, "GOLPE CRÍTICO!!!! " + "El enemigo " + en.getNombre()
						+ " ha contraatacado al jugador " + j.getNombre() + " y le ha hecho el doble de daño");
			}
			if (!j.estaVivo()) {
				hasPerdido();
			}
		} else {
			JOptionPane.showMessageDialog(frmJuego, "ENHORABUENA! Ganaste al enemigo nº " + this.getNumEnemigo());
			ganarExp(j);
			if (this.getNumEnemigo() == 10) {
				hasGanado();
			} else {
				crearEnemigo(en, this.getNumEnemigo());
			}
		}
		if (j.getPociones() > 0) {
			btnCurarse.setEnabled(true);
		} else {
			btnCurarse.setEnabled(false);
		}
	}

	void hasPerdido() {
		this.setNumEnemigo(1);
		this.setIntentos(0);
		reiniciar();

		this.setDerrotas(this.getDerrotas() + 1);
		if (this.getDerrotas() >= MAX_DERROTAS) {
			if (this.getDerrotas() == MAX_DERROTAS) {
				JOptionPane.showMessageDialog(frmJuego, "Venga va... te dejo salir que ya te has humillado bastante",
						"Este juego se te da terrible", JOptionPane.WARNING_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(frmJuego, "Como se puede perder tantas veces... Es digno de admiración",
						"Te han nominado al Óscar del fracaso", JOptionPane.WARNING_MESSAGE);
			}
			this.juegoTerminado = true;
		} else {
			JOptionPane.showMessageDialog(frmJuego,
					"Perdiste... Vuelve a empezar, no podrás salir de aquí hasta que ganes", "Que pena",
					JOptionPane.WARNING_MESSAGE);
		}
	}

	void hasGanado() {
		reiniciar();
		this.juegoTerminado = true;
		JOptionPane.showMessageDialog(frmJuego,
				"¡FELICIDADES!, has ganado, derrotaste a todos los enemigos, ya puedes salir del juego");
	}

	void reiniciar() {
		int azarAtaque2 = azar.nextInt(51, 101), azarDefensa2 = azar.nextInt(1, 51);
		int azarAtaque1 = azar.nextInt(51, 101), azarDefensa1 = azar.nextInt(1, 51);
		j = new Jugador("", 500, azarAtaque1, azarDefensa1, 500, 3, 0, 0, 100);
		en = new Enemigo("", 500, azarAtaque2, azarDefensa2, 10);
		this.setIntentos(0);
		this.setNumEnemigo(1);
		actualizarEstadisticas(j, en);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Juego window = new Juego();
					window.frmJuego.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Juego() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmJuego = new JFrame();
		frmJuego.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				if (juegoTerminado) {
					System.exit(0);
				} else {
					JOptionPane.showMessageDialog(frmJuego,
							"No podrás salir de aquí hasta que ganes (a no ser que pierdas más de 3 veces, tampoco vas a jugar para siempre)",
							"A dónde vas?", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		frmJuego.setTitle("JUEGO");
		frmJuego.getContentPane().setBackground(new Color(153, 193, 241));
		frmJuego.setBounds(100, 100, 450, 300);
		frmJuego.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frmJuego.getContentPane().setLayout(null);

		JLabel lblEnemigo = new JLabel();
		lblEnemigo.setBounds(374, 11, 60, 17);
		frmJuego.getContentPane().add(lblEnemigo);
		
		btnCurarse = new JButton("Curarse");
		btnCurarse.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (j.getPociones() <= 0) {
					btnCurarse.setEnabled(false);
					JOptionPane.showMessageDialog(frmJuego, "ERROR: No te quedan pociones", "No hagas trampas",
							JOptionPane.ERROR_MESSAGE);
				} else {
					btnCurarse.setEnabled(true);
					j.curarse();
					acabarTurno(en, j);
				}
				actualizarEstadisticas(j, en);
			}
		});
		btnCurarse.setBounds(289, 221, 105, 27);
		frmJuego.getContentPane().add(btnCurarse);

		JButton btnDefenderse = new JButton("Defenderse");
		btnDefenderse.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				j.defenderse(en);
				acabarTurno(en, j);
				actualizarEstadisticas(j, en);
			}
		});
		btnDefenderse.setBounds(172, 221, 105, 27);
		frmJuego.getContentPane().add(btnDefenderse);

		JButton btnAtacar = new JButton("Atacar");
		btnAtacar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				j.atacar(en);
				acabarTurno(en, j);
				actualizarEstadisticas(j, en);
			}
		});
		btnAtacar.setBounds(55, 221, 105, 27);
		frmJuego.getContentPane().add(btnAtacar);

		JLabel lblDesearSuerte = new JLabel("Hay 10 enemigos, buena suerte, la necesitarás");
		lblDesearSuerte.setBounds(79, 72, 283, 17);
		frmJuego.getContentPane().add(lblDesearSuerte);

		txtrEstadisticas = new JTextArea();
		txtrEstadisticas.setEditable(false);
		txtrEstadisticas.setText("");
		txtrEstadisticas.setBounds(89, 40, 273, 158);
		frmJuego.getContentPane().add(txtrEstadisticas);
		JLabel lblEstadisticas = new JLabel("Estadísticas");
		lblEstadisticas.setBounds(88, 11, 72, 17);
		frmJuego.getContentPane().add(lblEstadisticas);

		JLabel lblJugador = new JLabel("Jugador: ");
		lblJugador.setBounds(247, 11, 53, 17);
		frmJuego.getContentPane().add(lblJugador);

		JLabel lblJug = new JLabel("");
		lblJug.setBounds(302, 11, 60, 17);
		frmJuego.getContentPane().add(lblJug);

		JButton btnEmpezar = new JButton("EMPEZAR");
		txtrEstadisticas.setVisible(false);
		btnAtacar.setVisible(false);
		btnDefenderse.setVisible(false);
		btnCurarse.setVisible(false);
		lblJugador.setVisible(false);
		lblJug.setVisible(false);
		lblEstadisticas.setVisible(false);
		lblEnemigo.setVisible(false);
		
		btnEmpezar.setVisible(true);
		lblDesearSuerte.setVisible(true);

		btnEmpezar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				txtrEstadisticas.setVisible(true);
				actualizarEstadisticas(j, en);
				btnAtacar.setVisible(true);
				btnDefenderse.setVisible(true);
				btnCurarse.setVisible(true);
				lblJugador.setVisible(true);
				lblJug.setVisible(true);
				lblEstadisticas.setVisible(true);
				lblEnemigo.setVisible(true);
				
				btnEmpezar.setVisible(false);
				lblDesearSuerte.setVisible(false);

				String nombre;

				do {
					nombre = JOptionPane.showInputDialog(frmJuego, "Introduce tu nombre:");
					if (nombre != null && !nombre.isEmpty() && nombre.matches("[A-Z].{0,6}")) {
						j.setNombre(nombre);
					} else {
						JOptionPane.showMessageDialog(frmJuego,
								"ERROR: El nombre debe empezar por mayúscula y tener como máximo 7 caracteres",
								"Escribe bien", JOptionPane.ERROR_MESSAGE);
					}
				} while (nombre == null || !nombre.matches("[A-Z].{0,6}"));
				lblJug.setText(j.getNombre());
				actualizarEstadisticas(j, en);

			}
		});
		btnEmpezar.setBounds(165, 111, 105, 27);
		frmJuego.getContentPane().add(btnEmpezar);
	}
}
