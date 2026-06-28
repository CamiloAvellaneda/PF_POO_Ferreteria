package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import dao.ClienteDAO;
import modelo.Cliente;

public class ClientesFrame extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtDni;
	private JTextField txtNombre;
	private JTextField txtDireccion;
	private JTable tablaClientes;
	private DefaultTableModel modeloTabla;
	private ClienteDAO clienteDAO;

	public ClientesFrame() {
		clienteDAO = new ClienteDAO();
		setTitle("Mantenimiento de Registro de Clientes");
		setModal(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 800, 480);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 245, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("PADRÓN DE CLIENTES FRECUENTES");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setBounds(20, 15, 320, 25);
		contentPane.add(lblTitulo);
		
		JLabel lblDni = new JLabel("<html>DNI: <font color='red'>*</font></html>");
		lblDni.setFont(new Font("Arial", Font.BOLD, 12));
		lblDni.setBounds(20, 65, 80, 20);
		contentPane.add(lblDni);
		
		txtDni = new JTextField();
		txtDni.setBounds(110, 65, 140, 20);
		contentPane.add(txtDni);
		
		JLabel lblNombre = new JLabel("<html>Nombre: <font color='red'>*</font></html>");
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		lblNombre.setBounds(20, 105, 80, 20);
		contentPane.add(lblNombre);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(110, 105, 220, 20);
		contentPane.add(txtNombre);
		
		JLabel lblDir = new JLabel("Dirección:");
		lblDir.setFont(new Font("Arial", Font.BOLD, 12));
		lblDir.setBounds(20, 145, 80, 20);
		contentPane.add(lblDir);
		
		txtDireccion = new JTextField();
		txtDireccion.setBounds(110, 145, 220, 20);
		contentPane.add(txtDireccion);
		
		JButton btnGuardar = new JButton("REGISTRAR");
		btnGuardar.setBounds(20, 200, 110, 30);
		contentPane.add(btnGuardar);
		
		JButton btnActualizar = new JButton("ACTUALIZAR");
		btnActualizar.setBounds(140, 200, 110, 30);
		contentPane.add(btnActualizar);
		
		JButton btnEliminar = new JButton("ELIMINAR");
		btnEliminar.setBackground(new Color(231, 76, 60));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setBounds(20, 245, 110, 30);
		contentPane.add(btnEliminar);
		
		JButton btnBuscar = new JButton("BUSCAR");
		btnBuscar.setBounds(260, 64, 85, 23);
		contentPane.add(btnBuscar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(360, 65, 400, 340);
		contentPane.add(scrollPane);
		
		tablaClientes = new JTable();
		modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "DNI", "Nombre Completo", "Dirección" }) {
			private static final long serialVersionUID = 1L;
			public boolean isCellEditable(int r, int c) { return false; }
		};
		tablaClientes.setModel(modeloTabla);
		scrollPane.setViewportView(tablaClientes);
		
		// EVENTOS
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String dni = txtDni.getText().trim();
				String nom = txtNombre.getText().trim();
				String dir = txtDireccion.getText().trim();
				
				if(dni.isEmpty() || nom.isEmpty()) { 
		            JOptionPane.showMessageDialog(null, "Los campos marcados con (*) son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE); 
		            return; 
		        }
		        if(clienteDAO.buscarPorDni(dni) != null) { 
		            JOptionPane.showMessageDialog(null, "El DNI ya se encuentra registrado."); 
		            return; 
		        }
		        
		        Cliente c = new Cliente(); c.setDni(dni); c.setNombreCompleto(nom); c.setDireccion(dir);
		        if(clienteDAO.registrar(c)) { 
		            JOptionPane.showMessageDialog(null, "Cliente registrado."); listar(); limpiar(); 
		        }
			}
		});
		
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Cliente c = clienteDAO.buscarPorDni(txtDni.getText().trim());
				if(c != null) { txtNombre.setText(c.getNombreCompleto()); txtDireccion.setText(c.getDireccion()); }
				else { JOptionPane.showMessageDialog(null, "No encontrado."); }
			}
		});
		
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String dni = txtDni.getText().trim();
		        String nom = txtNombre.getText().trim();
		        
		        if(dni.isEmpty() || nom.isEmpty()) { 
		            JOptionPane.showMessageDialog(null, "Los campos marcados con (*) son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE); 
		            return; 
		        }
		        
		        if(clienteDAO.buscarPorDni(dni) == null) { 
		            JOptionPane.showMessageDialog(null, "El DNI ingresado no existe."); 
		            return; 
		        }
		        
		        Cliente c = new Cliente(); c.setDni(dni); c.setNombreCompleto(nom); c.setDireccion(txtDireccion.getText().trim());
		        if(clienteDAO.actualizar(c)) { 
		            JOptionPane.showMessageDialog(null, "Registro actualizado."); listar(); limpiar(); 
		        }
		    }
		});
		
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String dni = txtDni.getText().trim();
		        if(dni.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Ingrese el DNI del cliente a eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
		            return;
		        }
		        if(clienteDAO.buscarPorDni(dni) == null) { 
		            JOptionPane.showMessageDialog(null, "El cliente no existe en la base de datos."); 
		            return; 
		        }
		        
		        int confirmacion = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar al cliente con DNI " + dni + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		        
		        if (confirmacion == JOptionPane.YES_OPTION) {
		            if(clienteDAO.eliminar(dni)) { 
		                JOptionPane.showMessageDialog(null, "Cliente eliminado exitosamente."); listar(); limpiar(); 
		            } else {
		                JOptionPane.showMessageDialog(null, "Error al eliminar. Es posible que el cliente tenga comprobantes de venta asociados.");
		            }
		        }
		    }
		});
		
		listar();
	}
	
	private void listar() {
		List<Cliente> lista = clienteDAO.listar();
		modeloTabla.setRowCount(0);
		for (Cliente c : lista) {
			Object[] f = { c.getDni(), c.getNombreCompleto(), c.getDireccion() };
			modeloTabla.addRow(f);
		}
	}
	
	private void limpiar() { txtDni.setText(""); txtNombre.setText(""); txtDireccion.setText(""); txtDni.requestFocus(); }
}
