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
import dao.ProveedorDAO;
import modelo.Proveedor;

public class ProveedoresFrame extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtRuc;
	private JTextField txtRazon;
	private JTextField txtTelefono;
	private JTextField txtEmail;
	private JTable tablaProv;
	private DefaultTableModel modeloTabla;
	private ProveedorDAO proveedorDAO;

	public ProveedoresFrame() {
		proveedorDAO = new ProveedorDAO();
		setTitle("Mantenimiento de Catálogo de Proveedores");
		setModal(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 800, 480);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(245, 240, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("CATÁLOGO DE PROVEEDORES");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
		lblTitulo.setBounds(20, 15, 300, 25);
		contentPane.add(lblTitulo);
		
		JLabel lblRuc = new JLabel("<html>RUC: <font color='red'>*</font></html>");
		lblRuc.setFont(new Font("Arial", Font.BOLD, 12));
		lblRuc.setBounds(20, 65, 80, 20);
		contentPane.add(lblRuc);
		
		txtRuc = new JTextField();
		txtRuc.setBounds(110, 65, 140, 20);
		contentPane.add(txtRuc);
		
		JLabel lblRazon = new JLabel("<html>Razón Social: <font color='red'>*</font></html>");
		lblRazon.setFont(new Font("Arial", Font.BOLD, 12));
		lblRazon.setBounds(20, 105, 90, 20);
		contentPane.add(lblRazon);
		
		txtRazon = new JTextField();
		txtRazon.setBounds(110, 105, 220, 20);
		contentPane.add(txtRazon);
		
		JLabel lblTel = new JLabel("Teléfono:");
		lblTel.setFont(new Font("Arial", Font.BOLD, 12));
		lblTel.setBounds(20, 145, 80, 20);
		contentPane.add(lblTel);
		
		txtTelefono = new JTextField();
		txtTelefono.setBounds(110, 145, 220, 20);
		contentPane.add(txtTelefono);
		
		JLabel lblMail = new JLabel("Email:");
		lblMail.setFont(new Font("Arial", Font.BOLD, 12));
		lblMail.setBounds(20, 185, 80, 20);
		contentPane.add(lblMail);
		
		txtEmail = new JTextField();
		txtEmail.setBounds(110, 185, 220, 20);
		contentPane.add(txtEmail);
		
		JButton btnGuardar = new JButton("REGISTRAR");
		btnGuardar.setBounds(20, 240, 110, 30);
		contentPane.add(btnGuardar);
		
		JButton btnActualizar = new JButton("ACTUALIZAR");
		btnActualizar.setBounds(140, 240, 110, 30);
		contentPane.add(btnActualizar);
		
		JButton btnEliminar = new JButton("ELIMINAR");
		btnEliminar.setBackground(new Color(231, 76, 60));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setBounds(20, 285, 110, 30);
		contentPane.add(btnEliminar);
		
		JButton btnBuscar = new JButton("BUSCAR");
		btnBuscar.setBounds(260, 64, 85, 23);
		contentPane.add(btnBuscar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(360, 65, 400, 340);
		contentPane.add(scrollPane);
		
		tablaProv = new JTable();
		modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "RUC", "Razón Social", "Teléfono" }) {
			private static final long serialVersionUID = 1L;
			public boolean isCellEditable(int r, int c) { return false; }
		};
		tablaProv.setModel(modeloTabla);
		scrollPane.setViewportView(tablaProv);
		
		// EVENTOS (RF25, RF26, RF27)
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String ruc = txtRuc.getText().trim();
		        String raz = txtRazon.getText().trim();
		        
		        if(ruc.isEmpty() || raz.isEmpty()) { 
		            JOptionPane.showMessageDialog(null, "Los campos marcados con (*) son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE); 
		            return; 
		        }
		        if(proveedorDAO.buscarPorRuc(ruc) != null) { 
		            JOptionPane.showMessageDialog(null, "El RUC ya se encuentra registrado en el sistema."); 
		            return; 
		        }
		        
		        Proveedor p = new Proveedor(); p.setRuc(ruc); p.setRazonSocial(raz); p.setTelefono(txtTelefono.getText().trim()); p.setEmail(txtEmail.getText().trim());
		        if(proveedorDAO.registrar(p)) { 
		            JOptionPane.showMessageDialog(null, "Proveedor guardado exitosamente."); listar(); limpiar(); 
		        }
		    }
		});
		
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Proveedor p = proveedorDAO.buscarPorRuc(txtRuc.getText().trim());
				if(p != null) { txtRazon.setText(p.getRazonSocial()); txtTelefono.setText(p.getTelefono()); txtEmail.setText(p.getEmail()); }
				else { JOptionPane.showMessageDialog(null, "No encontrado."); }
			}
		});
		
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String ruc = txtRuc.getText().trim();
		        String raz = txtRazon.getText().trim();
		        
		        if(ruc.isEmpty() || raz.isEmpty()) { 
		            JOptionPane.showMessageDialog(null, "Los campos marcados con (*) son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE); 
		            return; 
		        }
		        if(proveedorDAO.buscarPorRuc(ruc) == null) { 
		            JOptionPane.showMessageDialog(null, "El RUC ingresado no existe."); 
		            return; 
		        }
		        
		        Proveedor p = new Proveedor(); p.setRuc(ruc); p.setRazonSocial(raz); p.setTelefono(txtTelefono.getText().trim()); p.setEmail(txtEmail.getText().trim());
		        if(proveedorDAO.actualizar(p)) { 
		            JOptionPane.showMessageDialog(null, "Contacto actualizado."); listar(); limpiar(); 
		        }
		    }
		});
		
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String ruc = txtRuc.getText().trim();
		        if(ruc.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Ingrese el RUC del proveedor a eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
		            return;
		        }
		        if(proveedorDAO.buscarPorRuc(ruc) == null) { 
		            JOptionPane.showMessageDialog(null, "El proveedor no existe en la base de datos."); 
		            return; 
		        }
		        
		        int confirmacion = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar al proveedor " + ruc + " permanentemente?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		        
		        if (confirmacion == JOptionPane.YES_OPTION) {
		            if(proveedorDAO.eliminar(ruc)) { 
		                JOptionPane.showMessageDialog(null, "Proveedor eliminado."); listar(); limpiar(); 
		            } else { 
		                JOptionPane.showMessageDialog(null, "Error: El proveedor posee productos asociados activos. No se puede eliminar por integridad de datos.", "Error SQL", JOptionPane.ERROR_MESSAGE); 
		            }
		        }
		    }
		});
		
		listar();
	}
	
	private void listar() {
		List<Proveedor> lista = proveedorDAO.listar();
		modeloTabla.setRowCount(0);
		for (Proveedor p : lista) {
			Object[] f = { p.getRuc(), p.getRazonSocial(), p.getTelefono() };
			modeloTabla.addRow(f);
		}
	}
	
	private void limpiar() { txtRuc.setText(""); txtRazon.setText(""); txtTelefono.setText(""); txtEmail.setText(""); txtRuc.requestFocus(); }
}
