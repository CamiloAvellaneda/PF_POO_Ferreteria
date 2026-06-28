package vista;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import dao.UsuarioDAO;
import modelo.Usuario;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JPasswordField;
import javax.swing.KeyStroke;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import java.awt.event.KeyEvent;

public class LoginFrame extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUsuario;
	int intentos = 0;
	private JPasswordField txtPassword;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public LoginFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 433, 244);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(142, 182, 221));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("SISTEMA FERRETERIA");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setBounds(147, 11, 235, 17);
		lblNewLabel.setFont(new Font("Arial", Font.BOLD, 16));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Usuario:");
		lblNewLabel_1.setFont(new Font("Arial", Font.BOLD, 14));
		lblNewLabel_1.setBounds(38, 66, 95, 17);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Contraseña:");
		lblNewLabel_1_1.setFont(new Font("Arial", Font.BOLD, 14));
		lblNewLabel_1_1.setBounds(38, 101, 95, 17);
		contentPane.add(lblNewLabel_1_1);
		
		txtUsuario = new JTextField();
		txtUsuario.setBounds(143, 65, 207, 20);
		contentPane.add(txtUsuario);
		txtUsuario.setColumns(10);
		
		txtPassword = new JPasswordField();
		txtPassword.setBounds(143, 100, 207, 20);
		contentPane.add(txtPassword);
		
		JButton btnIngresar = new JButton("INGRESAR");
		btnIngresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String usuario = txtUsuario.getText().trim();
				String password = new String(txtPassword.getPassword()).trim();

				if (usuario.isEmpty() || password.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}

				try {
					UsuarioDAO dao = new UsuarioDAO();
					// Inicio de Sesión con MySQL (RF01)
					Usuario usuAutenticado = dao.login(usuario, password); 

					if (usuAutenticado != null) {
						intentos = 0;
						JOptionPane.showMessageDialog(null, "¡Bienvenido " + usuAutenticado.getRol() + "!");
												
						PrincipalFrame principal = new PrincipalFrame(usuAutenticado);
						principal.setVisible(true);
						LoginFrame.this.dispose();
					}
					
				} catch (Exception ex) {
					String mensajeError = ex.getMessage();
					
					if (mensajeError.contains("BLOQUEADA") || mensajeError.contains("bloqueada permanentemente")) {
						JOptionPane.showMessageDialog(null, mensajeError, "Cuenta Bloqueada", JOptionPane.ERROR_MESSAGE);
						System.exit(0);
					} 
					else {
						intentos++;
						
						if (intentos >= 3) { // Bloqueo definitivo y cierre de la aplicación (RF02)
							JOptionPane.showMessageDialog(null, "Demasiados intentos erróneos en esta sesión.\nEl sistema se cerrará por seguridad.", "Cierre de Seguridad", JOptionPane.ERROR_MESSAGE);
							System.exit(0); 
						} else {
							JOptionPane.showMessageDialog(null, mensajeError + "\n(Intento de sesión: " + intentos + " de 3)", "Aviso", JOptionPane.WARNING_MESSAGE);
						}
					}
				}			
			}
		});
		
		btnIngresar.setFont(new Font("Arial", Font.BOLD, 12));
		btnIngresar.setBounds(147, 152, 95, 23);
		contentPane.add(btnIngresar);
		
		this.getRootPane().setDefaultButton(btnIngresar);
		
		JButton btnSalir = new JButton("SALIR");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setFont(new Font("Arial", Font.BOLD, 12));
		btnSalir.setBounds(255, 152, 95, 23);
		contentPane.add(btnSalir);
		
		KeyStroke escapeKeyStroke = KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0);
		this.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(escapeKeyStroke, "CERRAR_VENTANA");
		this.getRootPane().getActionMap().put("CERRAR_VENTANA", new AbstractAction() {
		    /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			public void actionPerformed(ActionEvent e) {
		        btnSalir.doClick();
		    }
		});		
	}
}
