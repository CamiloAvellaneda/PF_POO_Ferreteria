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

import dao.ProductoDAO;
import modelo.Producto;

import dao.ProveedorDAO;
import modelo.Proveedor;
import javax.swing.JComboBox;

public class ProductosFrame extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtCodigo;
	private JTextField txtNombre;
	private JTextField txtCompra;
	private JTextField txtVenta;
	private JTextField txtStock;
	
	private JTable tablaProductos;
	private DefaultTableModel modeloTabla;
	
	private ProductoDAO productoDAO;
	
	private JComboBox<String> cmbProveedor;
	private ProveedorDAO proveedorDAO;		

	public ProductosFrame() {
		productoDAO = new ProductoDAO();
			
		setTitle("Mantenimiento de Catálogo de Productos");
		setModal(true);
		// 
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 954, 500);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 244, 248));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("GESTIÓN DE PRODUCTOS");
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		lblTitulo.setBounds(20, 15, 260, 25);
		contentPane.add(lblTitulo);
		
		JLabel lblCodigo = new JLabel("<html>Código: <font color='red'>*</font></html>");
		lblCodigo.setFont(new Font("Arial", Font.BOLD, 12));
		lblCodigo.setBounds(20, 65, 80, 20);
		contentPane.add(lblCodigo);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(110, 65, 204, 20);
		contentPane.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		JLabel lblNombre = new JLabel("<html>Nombre: <font color='red'>*</font></html>");
		lblNombre.setFont(new Font("Arial", Font.BOLD, 12));
		lblNombre.setBounds(20, 105, 80, 20);
		contentPane.add(lblNombre);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(110, 105, 204, 20);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);
		
		JLabel lblCompra = new JLabel("<html>P. Compra: <font color='red'>*</font></html>");
		lblCompra.setFont(new Font("Arial", Font.BOLD, 12));
		lblCompra.setBounds(20, 145, 80, 20);
		contentPane.add(lblCompra);
		
		txtCompra = new JTextField();
		txtCompra.setBounds(110, 145, 204, 20);
		contentPane.add(txtCompra);
		txtCompra.setColumns(10);
		
		JLabel lblVenta = new JLabel("<html>P. Venta: <font color='red'>*</font></html>");
		lblVenta.setFont(new Font("Arial", Font.BOLD, 12));
		lblVenta.setBounds(20, 185, 80, 20);
		contentPane.add(lblVenta);
		
		txtVenta = new JTextField();
		txtVenta.setBounds(110, 185, 204, 20);
		contentPane.add(txtVenta);
		txtVenta.setColumns(10);
		
		JLabel lblStock = new JLabel("<html>Stock: <font color='red'>*</font></html>");
		lblStock.setFont(new Font("Arial", Font.BOLD, 12));
		lblStock.setBounds(20, 225, 80, 20);
		contentPane.add(lblStock);
		
		txtStock = new JTextField();
		txtStock.setBounds(110, 225, 204, 20);
		contentPane.add(txtStock);
		txtStock.setColumns(10);
		
		JLabel lblProveedor = new JLabel("Proveedor:");
		lblProveedor.setFont(new Font("Arial", Font.BOLD, 12));
		lblProveedor.setBounds(20, 255, 80, 20);
		contentPane.add(lblProveedor);

		cmbProveedor = new JComboBox<String>();
		cmbProveedor.setBounds(110, 255, 204, 20);
		contentPane.add(cmbProveedor);

		cmbProveedor.addItem("00000000000 - NINGUNO"); // Opción por defecto (Opcional - RF29)
		proveedorDAO = new ProveedorDAO();
		List<Proveedor> provs = proveedorDAO.listar();
		for(Proveedor pr : provs) {
		    cmbProveedor.addItem(pr.getRuc() + " - " + pr.getRazonSocial());
		}				
		
		// --- BOTONES DE OPERACIONES ---
		
		// RF14: Botón Guardar
		JButton btnGuardar = new JButton("GUARDAR");
		btnGuardar.setFont(new Font("Arial", Font.BOLD, 11));
		btnGuardar.setBounds(74, 300, 115, 30);
		contentPane.add(btnGuardar);
		
		// RF18: Botón Actualizar
		JButton btnActualizar = new JButton("ACTUALIZAR");
		btnActualizar.setFont(new Font("Arial", Font.BOLD, 11));
		btnActualizar.setBounds(199, 300, 115, 30);
		contentPane.add(btnActualizar);
		
		// RF20: Botón Eliminar
		JButton btnEliminar = new JButton("ELIMINAR");
		btnEliminar.setBackground(new Color(231, 76, 60));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFont(new Font("Arial", Font.BOLD, 11));
		btnEliminar.setBounds(74, 345, 115, 30);
		contentPane.add(btnEliminar);
		
		// Botón Limpiar Campos
		JButton btnLimpiar = new JButton("LIMPIAR");
		btnLimpiar.setFont(new Font("Arial", Font.BOLD, 11));
		btnLimpiar.setBounds(199, 345, 115, 30);
		contentPane.add(btnLimpiar);
		
		// RF22: Botón Buscar por Código exacto
		JButton btnBuscar = new JButton("BUSCAR");
		btnBuscar.setFont(new Font("Arial", Font.BOLD, 11));
		btnBuscar.setBounds(324, 64, 85, 23);
		contentPane.add(btnBuscar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(419, 65, 509, 360);
		contentPane.add(scrollPane);
		
		tablaProductos = new JTable();
		modeloTabla = new DefaultTableModel(
			new Object[][] {},
			new String[] { "Código", "Nombre", "P. Compra", "P. Venta", "Stock", "Proveedor"}
		) {
			private static final long serialVersionUID = 1L;
			
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		
		tablaProductos.setModel(modeloTabla);
		tablaProductos.setFont(new Font("Arial", Font.PLAIN, 12));
		scrollPane.setViewportView(tablaProductos);
				
		// Acción del Botón Guardar (RF14 + Validación RF15)
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (validarCamposVacios()) {
					JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				try {
					String codigo = txtCodigo.getText().trim();
					String nombre = txtNombre.getText().trim();
					double compra = Double.parseDouble(txtCompra.getText().trim());
					double venta = Double.parseDouble(txtVenta.getText().trim());
					int stock = Integer.parseInt(txtStock.getText().trim());
					
					String itemSeleccionado = cmbProveedor.getSelectedItem().toString();
					String rucProv = itemSeleccionado.split(" - ")[0];
					if(rucProv.equals("00000000000")) rucProv = null;									
					
					// RF15: Validación restrictiva de rentabilidad
					if (venta <= compra) {
						JOptionPane.showMessageDialog(null, "Error: El precio de venta debe ser MAYOR al precio de costo.", "Regla de Negocio", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					if (productoDAO.buscarPorCodigo(codigo) != null) {
						JOptionPane.showMessageDialog(null, "El código ingresado ya se encuentra registrado.", "Código Duplicado", JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					Producto p = new Producto();
					p.setCodigo(codigo);
					p.setNombre(nombre);
					p.setPrecioCompra(compra);
					p.setPrecioVenta(venta);
					p.setStockActual(stock);
					p.setProveedorRuc(rucProv);
					
					if (productoDAO.registrar(p)) {
						JOptionPane.showMessageDialog(null, "Producto registrado correctamente en MySQL.");
						listarEnTabla();
						limpiarCampos();
					} else {
						JOptionPane.showMessageDialog(null, "Error al guardar en la base de datos.");
					}
					
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Precios y Stock deben contener valores numéricos válidos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		// Acción del Botón Buscar (RF22)
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String codigo = txtCodigo.getText().trim();
				if (codigo.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Ingrese un código para realizar la búsqueda.", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				Producto p = productoDAO.buscarPorCodigo(codigo);
				if (p != null) {
					txtNombre.setText(p.getNombre());
					txtCompra.setText(String.valueOf(p.getPrecioCompra()));
					txtVenta.setText(String.valueOf(p.getPrecioVenta()));
					txtStock.setText(String.valueOf(p.getStockActual()));
					
					if (p.getProveedorRuc() != null) {
					    for (int i = 0; i < cmbProveedor.getItemCount(); i++) {
					        if (cmbProveedor.getItemAt(i).startsWith(p.getProveedorRuc())) {
					            cmbProveedor.setSelectedIndex(i);
					            break;
					        }
					    }
					} else {
					    cmbProveedor.setSelectedIndex(0);
					}					
				} else {
					JOptionPane.showMessageDialog(null, "No se encontró ningún producto con el código especificado.", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		
		// Acción del Botón Actualizar (RF18)
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (validarCamposVacios()) {
					JOptionPane.showMessageDialog(null, "Complete los campos para actualizar el registro.", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				String codigo = txtCodigo.getText().trim();
		        
		        if (productoDAO.buscarPorCodigo(codigo) == null) {
		            JOptionPane.showMessageDialog(null, "El código ingresado no existe en la BD. No se puede actualizar.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
		            return;
		        }				
				
				try {
					String nombre = txtNombre.getText().trim();
					double compra = Double.parseDouble(txtCompra.getText().trim());
					double venta = Double.parseDouble(txtVenta.getText().trim());
					int stock = Integer.parseInt(txtStock.getText().trim());
					
					String itemSeleccionado = cmbProveedor.getSelectedItem().toString();
					String rucProv = itemSeleccionado.split(" - ")[0];
					if(rucProv.equals("00000000000")) rucProv = null;					
					
					if (venta <= compra) {
						JOptionPane.showMessageDialog(null, "El precio de venta debe ser mayor al de costo.", "Regla de Negocio", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					Producto p = new Producto();
					p.setCodigo(codigo);
					p.setNombre(nombre);
					p.setPrecioCompra(compra);
					p.setPrecioVenta(venta);
					p.setStockActual(stock);
					p.setProveedorRuc(rucProv);
					
					if (productoDAO.actualizar(p)) {
						JOptionPane.showMessageDialog(null, "Producto actualizado con éxito.");
						listarEnTabla();
						limpiarCampos();
					} else {
						JOptionPane.showMessageDialog(null, "Error al actualizar las variables del producto.");
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Verifique los valores numéricos ingresados.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		// Acción del Botón Eliminar (RF20)
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String codigo = txtCodigo.getText().trim();
				
				if (codigo.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Escriba o busque el código del producto a eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				if (productoDAO.buscarPorCodigo(codigo) == null) {
		            JOptionPane.showMessageDialog(null, "El código '" + codigo + "' no existe en el sistema.", "Error", JOptionPane.ERROR_MESSAGE);
		            return;
		        }				
				
				int confirmacion = JOptionPane.showConfirmDialog(null, "¿Está seguro de eliminar de forma permanente el producto " + codigo + "?", "Confirmación de Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
				
				if (confirmacion == JOptionPane.YES_OPTION) {
					if (productoDAO.eliminar(codigo)) {
						JOptionPane.showMessageDialog(null, "Producto eliminado correctamente de los registros.");
						listarEnTabla();
						limpiarCampos();
					} else {
						JOptionPane.showMessageDialog(null, "No se pudo eliminar el registro. Puede estar vinculado a otra entidad.");
					}
				}
			}
		});
		
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiarCampos();
			}
		});
		
		// Cargar la JTable con los datos de MySQL al abrir la ventana (RF21)
		listarEnTabla();
	}
	
	private void listarEnTabla() {
		List<Producto> lista = productoDAO.listarProductos();
		modeloTabla.setRowCount(0);
		
		Object[] fila = new Object[6];
		for (int i = 0; i < lista.size(); i++) {
			fila[0] = lista.get(i).getCodigo();
			fila[1] = lista.get(i).getNombre();
			fila[2] = lista.get(i).getPrecioCompra();
			fila[3] = lista.get(i).getPrecioVenta();
			fila[4] = lista.get(i).getStockActual();
			
			// RF29: Recuperar el RUC del proveedor y evaluar si es nulo
	        String rucProv = lista.get(i).getProveedorRuc();
	        fila[5] = (rucProv == null) ? "NINGUNO" : rucProv;			
			
			modeloTabla.addRow(fila);
		}
	}
	
	private void limpiarCampos() {
		txtCodigo.setText("");
		txtNombre.setText("");
		txtCompra.setText("");
		txtVenta.setText("");
		txtStock.setText("");
		
		cmbProveedor.setSelectedIndex(0);
		
		txtCodigo.requestFocus();			
	}
	
	private boolean validarCamposVacios() {
		return txtCodigo.getText().trim().isEmpty() || 
			   txtNombre.getText().trim().isEmpty() || 
			   txtCompra.getText().trim().isEmpty() || 
			   txtVenta.getText().trim().isEmpty() || 
			   txtStock.getText().trim().isEmpty();
	}
}