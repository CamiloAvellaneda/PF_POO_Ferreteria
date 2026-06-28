package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import modelo.Usuario;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class PrincipalFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;    
    private Usuario usuarioSesion;
    
    private JButton btnMantenimientoProductos;
    private JButton btnGestionUsuarios;
    private JButton btnPuntoVenta;
    private JButton btnClientes;
	private JButton btnProveedores;    

    public PrincipalFrame(Usuario usuario) {
        this.usuarioSesion = usuario;
        
        setTitle("Sistema de Gestión - Ferretería Central");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 500);
        setLocationRelativeTo(null);
        //setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 245, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
        
        JLabel lblBienvenida = new JLabel("¡Bienvenido al Sistema!");
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 22));
        lblBienvenida.setBounds(30, 25, 350, 30);
        contentPane.add(lblBienvenida);
        
        JLabel lblInfoUsuario = new JLabel("Usuario: " + usuarioSesion.getUsername() + " | Rol: " + usuarioSesion.getRol());
        lblInfoUsuario.setFont(new Font("Arial", Font.ITALIC, 12));
        lblInfoUsuario.setBounds(30, 60, 400, 20);
        contentPane.add(lblInfoUsuario);
        
        btnPuntoVenta = new JButton("Punto de Venta (Caja)");
        btnPuntoVenta.setFont(new Font("Arial", Font.PLAIN, 14));
		btnPuntoVenta.setBounds(40, 110, 260, 50);
		contentPane.add(btnPuntoVenta);        
		
		btnClientes = new JButton("Gestión de Clientes");
		btnClientes.setFont(new Font("Arial", Font.PLAIN, 14));
		btnClientes.setBounds(40, 180, 260, 50);
		contentPane.add(btnClientes);		
        
		btnMantenimientoProductos = new JButton("Mantenimiento de Productos");
		btnMantenimientoProductos.setFont(new Font("Arial", Font.PLAIN, 14));
		btnMantenimientoProductos.setBounds(40, 250, 260, 50);
		contentPane.add(btnMantenimientoProductos);
		
		btnProveedores = new JButton("Gestión de Proveedores");
		btnProveedores.setFont(new Font("Arial", Font.PLAIN, 14));
		btnProveedores.setBounds(40, 320, 260, 50);
		contentPane.add(btnProveedores);		
        
		btnGestionUsuarios = new JButton("Gestión de Personal / Usuarios");
		btnGestionUsuarios.setFont(new Font("Arial", Font.PLAIN, 14));
		btnGestionUsuarios.setBounds(40, 390, 260, 50);
		contentPane.add(btnGestionUsuarios);
        
        // Botón Cerrar Sesión (RF08)
		JButton btnCerrarSesion = new JButton("Cerrar Sesión");
		btnCerrarSesion.setBackground(new Color(231, 76, 60));
		btnCerrarSesion.setForeground(Color.WHITE);
		btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 12));
		btnCerrarSesion.setBounds(470, 25, 130, 30);
		contentPane.add(btnCerrarSesion);
        
        // Evento para Cerrar Sesión (RF08)
        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int opcion = JOptionPane.showConfirmDialog(null, "¿Está seguro de cerrar sesión?", "Salir", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    LoginFrame login = new LoginFrame();
                    login.setVisible(true);
                    dispose();
                }
            }
        });
        
        btnPuntoVenta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new VentaFrame().setVisible(true);
			}
		});
		
		btnClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new ClientesFrame().setVisible(true);
			}
		});
		
		btnMantenimientoProductos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new ProductosFrame().setVisible(true);
			}
		});
		
		btnProveedores.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new ProveedoresFrame().setVisible(true);
			}
		});     

        configurarPermisosPorRol();
    }

    private void configurarPermisosPorRol() {
        if (usuarioSesion.getRol().equalsIgnoreCase("Vendedor")) { // Diferenciación de Permisos (RF03)
        	// El vendedor SÍ puede vender y SÍ puede registrar clientes para asociarlos al ticket (RF30)
			btnPuntoVenta.setEnabled(true);
			btnClientes.setEnabled(true);
			
			// El vendedor NO puede alterar catálogos, proveedores ni otros accesos de administración
			btnMantenimientoProductos.setEnabled(false);
			btnProveedores.setEnabled(false);
			btnGestionUsuarios.setEnabled(false);
			
			btnMantenimientoProductos.setToolTipText("Acceso Restringido: Se requiere rol Administrador.");
			btnProveedores.setToolTipText("Acceso Restringido: Se requiere rol Administrador.");
			btnGestionUsuarios.setToolTipText("Acceso Restringido: Se requiere rol Administrador.");
        }
    }
}
