package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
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
import dao.ProductoDAO;
import dao.VentaDAO;
import modelo.Cliente;
import modelo.DetalleVenta;
import modelo.Producto;

public class VentaFrame extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtTicket;
	private JTextField txtDni;
	private JTextField txtCodigoPro;
	private JTextField txtCantidad;
	
	private JLabel lblNombreCliente;
	private JLabel lblSubtotal;
	private JLabel lblIgv;
	private JLabel lblTotal;
	
	private JTable tablaCarrito;
	private DefaultTableModel modeloCarrito;
	
	private List<DetalleVenta> listaCarrito;
	
	private VentaDAO ventaDAO;
	private ClienteDAO clienteDAO;
	private ProductoDAO productoDAO;

	public VentaFrame() {
		ventaDAO = new VentaDAO();
		clienteDAO = new ClienteDAO();
		productoDAO = new ProductoDAO();
		listaCarrito = new ArrayList<>();
		
		setTitle("Punto de Venta - Registro de Compras");
		setModal(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 850, 520);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(242, 246, 250));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// --- FOLIO Y CLIENTE ---
		JLabel lblTicket = new JLabel("N° Ticket:");
		lblTicket.setFont(new Font("Arial", Font.BOLD, 12));
		lblTicket.setBounds(20, 20, 70, 20);
		contentPane.add(lblTicket);
		
		txtTicket = new JTextField();
		txtTicket.setEditable(false);
		txtTicket.setBounds(95, 20, 120, 20);
		contentPane.add(txtTicket);
		
		JLabel lblDni = new JLabel("DNI Cliente:");
		lblDni.setFont(new Font("Arial", Font.BOLD, 12));
		lblDni.setBounds(240, 20, 80, 20);
		contentPane.add(lblDni);
		
		txtDni = new JTextField();
		txtDni.setBounds(325, 20, 100, 20);
		contentPane.add(txtDni);
		
		JButton btnBuscarCliente = new JButton("Buscar");
		btnBuscarCliente.setBounds(435, 19, 85, 23);
		contentPane.add(btnBuscarCliente);
		
		lblNombreCliente = new JLabel("Cliente: Público en General");
		lblNombreCliente.setFont(new Font("Arial", Font.ITALIC, 12));
		lblNombreCliente.setBounds(535, 20, 280, 20);
		contentPane.add(lblNombreCliente);
		
		// --- CONTROLES DE PRODUCTO ---
		JPanel panelProd = new JPanel();
		panelProd.setBackground(new Color(230, 235, 242));
		panelProd.setBounds(20, 60, 795, 55);
		contentPane.add(panelProd);
		panelProd.setLayout(null);
		
		JLabel lblCodPro = new JLabel("Cód. Producto:");
		lblCodPro.setFont(new Font("Arial", Font.BOLD, 12));
		lblCodPro.setBounds(15, 18, 100, 20);
		panelProd.add(lblCodPro);
		
		txtCodigoPro = new JTextField();
		txtCodigoPro.setBounds(115, 18, 110, 20);
		panelProd.add(txtCodigoPro);
		
		JLabel lblCant = new JLabel("Cantidad:");
		lblCant.setFont(new Font("Arial", Font.BOLD, 12));
		lblCant.setBounds(250, 18, 70, 20);
		panelProd.add(lblCant);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(320, 18, 60, 20);
		panelProd.add(txtCantidad);
		
		JButton btnAgregar = new JButton("AGREGAR AL CARRITO");
		btnAgregar.setFont(new Font("Arial", Font.BOLD, 11));
		btnAgregar.setBounds(410, 14, 170, 28);
		panelProd.add(btnAgregar);
		
		// RF36: Botón Remover Línea del carrito
		JButton btnRemover = new JButton("REMOVER SELECCIÓN");
		btnRemover.setBackground(new Color(231, 76, 60));
		btnRemover.setForeground(Color.WHITE);
		btnRemover.setFont(new Font("Arial", Font.BOLD, 11));
		btnRemover.setBounds(595, 14, 180, 28);
		panelProd.add(btnRemover);
		
		// --- TABLA JTABLE DEL CARRITO (RF34) ---
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 135, 795, 220);
		contentPane.add(scrollPane);
		
		tablaCarrito = new JTable();
		modeloCarrito = new DefaultTableModel(
			new Object[][] {},
			new String[] { "Código", "Descripción", "Cantidad", "Precio Unit.", "Subtotal" }
		) {
			private static final long serialVersionUID = 1L;
			public boolean isCellEditable(int r, int c) { return false; }
		};
		tablaCarrito.setModel(modeloCarrito);
		scrollPane.setViewportView(tablaCarrito);
		
		// --- PANELES DE INFORME Y TOTALES (RF37) ---
		JLabel lblS = new JLabel("Subtotal: S/.");
		lblS.setFont(new Font("Arial", Font.BOLD, 13));
		lblS.setBounds(600, 375, 100, 20);
		contentPane.add(lblS);
		
		lblSubtotal = new JLabel("0.00");
		lblSubtotal.setFont(new Font("Arial", Font.PLAIN, 13));
		lblSubtotal.setBounds(710, 375, 100, 20);
		contentPane.add(lblSubtotal);
		
		JLabel lblI = new JLabel("IGV (18%): S/.");
		lblI.setFont(new Font("Arial", Font.BOLD, 13));
		lblI.setBounds(600, 400, 100, 20);
		contentPane.add(lblI);
		
		lblIgv = new JLabel("0.00");
		lblIgv.setFont(new Font("Arial", Font.PLAIN, 13));
		lblIgv.setBounds(710, 400, 100, 20);
		contentPane.add(lblIgv);
		
		JLabel lblT = new JLabel("Total Bruto: S/.");
		lblT.setFont(new Font("Arial", Font.BOLD, 15));
		lblT.setBounds(590, 430, 120, 20);
		contentPane.add(lblT);
		
		lblTotal = new JLabel("0.00");
		lblTotal.setFont(new Font("Arial", Font.BOLD, 15));
		lblTotal.setForeground(new Color(46, 204, 113));
		lblTotal.setBounds(710, 430, 100, 20);
		contentPane.add(lblTotal);
		
		JButton btnFinalizar = new JButton("FINALIZAR Y COBRAR VENTA");
		btnFinalizar.setBackground(new Color(46, 139, 87));
		btnFinalizar.setForeground(Color.WHITE);
		btnFinalizar.setFont(new Font("Arial", Font.BOLD, 13));
		btnFinalizar.setBounds(20, 415, 260, 45);
		contentPane.add(btnFinalizar);
		
		// --- EVENTOS / CONTROLADORES ---
		
		// Evento Buscar Cliente (RF32)
		btnBuscarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String dni = txtDni.getText().trim();
				Cliente c = clienteDAO.buscarPorDni(dni);
				if (c != null) {
					lblNombreCliente.setText("Cliente: " + c.getNombreCompleto());
				} else {
					lblNombreCliente.setText("Cliente: No registrado (Público General)");
					JOptionPane.showMessageDialog(null, "Cliente no registrado. Se procesará como Público General.");
				}
			}
		});
		
		// Evento Agregar Línea al Carrito (RF34 + Restricción Stock RF35)
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String cod = txtCodigoPro.getText().trim();
				String cantStr = txtCantidad.getText().trim();
				
				if (cod.isEmpty() || cantStr.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Complete código y cantidad.");
					return;
				}
				
				try {
					int cant = Integer.parseInt(cantStr);
					if (cant <= 0) {
						JOptionPane.showMessageDialog(null, "Ingrese una cantidad válida.");
						return;
					}
					
					Producto p = productoDAO.buscarPorCodigo(cod);
					if (p == null) {
						JOptionPane.showMessageDialog(null, "El producto no existe en el catálogo.");
						return;
					}
					
					// RF35: Comprobación restrictiva contra el stock real de MySQL
					if (cant > p.getStockActual()) {
						JOptionPane.showMessageDialog(null, "Inventario Insuficiente.\nStock Actual en MySQL: " + p.getStockActual(), "Sobregiro de Almacén", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					DetalleVenta det = new DetalleVenta();
					det.setProductoCodigo(p.getCodigo());
					det.setProductoNombre(p.getNombre());
					det.setCantidad(cant);
					det.setPrecioVenta(p.getPrecioVenta());
					det.setSubtotal(p.getPrecioVenta() * cant);
					
					listaCarrito.add(det);
					refrescarTablaCarrito();
					calcularTotalesMatematicos();
					
					txtCodigoPro.setText("");
					txtCantidad.setText("");
					txtCodigoPro.requestFocus();
					
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "La cantidad debe ser numérica.");
				}
			}
		});
		
		// Evento Remover línea seleccionada (RF36)
		btnRemover.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tablaCarrito.getSelectedRow();
				if (fila >= 0) {
					listaCarrito.remove(fila);
					refrescarTablaCarrito();
					calcularTotalesMatematicos();
				} else {
					JOptionPane.showMessageDialog(null, "Seleccione una fila de la tabla del carrito para remover.");
				}
			}
		});
		
		// Evento Finalizar Operación, Descontar MySQL y Exportar Ticket TXT (RF38 + RF39)
		btnFinalizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (listaCarrito.isEmpty()) {
					JOptionPane.showMessageDialog(null, "El carrito de compras se encuentra vacío.");
					return;
				}
				
				String ticket = txtTicket.getText();
				String dniCliente = txtDni.getText().trim();
				double total = Double.parseDouble(lblTotal.getText());
				double igv = Double.parseDouble(lblIgv.getText());
				
				// 1. Procesar en Base de Datos (Manejo de Transacciones ACID)
				if (ventaDAO.procesarVentaCompleta(ticket, dniCliente, total, igv, listaCarrito)) {
					
					// 2. Exportar Comprobante Físico TXT empleando java.io (RF39)
					exportarTicketArchivoTexto(ticket, dniCliente, total, igv);
					
					JOptionPane.showMessageDialog(null, "¡Venta procesada con éxito!\nComprobante " + ticket + ".txt generado en la carpeta raíz.");
					
					listaCarrito.clear();
					refrescarTablaCarrito();
					calcularTotalesMatematicos();
					txtDni.setText("");
					lblNombreCliente.setText("Cliente: Público en General");
					txtTicket.setText(ventaDAO.generarNumeroTicket());
				} else {
					JOptionPane.showMessageDialog(null, "Fallo crítico al procesar la venta. Transacción revertida.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		// Carga del primer correlativo al abrir el formulario (RF33)
		txtTicket.setText(ventaDAO.generarNumeroTicket());
	}
	
	private void refrescarTablaCarrito() {
		modeloCarrito.setRowCount(0);
		for (DetalleVenta d : listaCarrito) {
			Object[] f = { d.getProductoCodigo(), d.getProductoNombre(), d.getCantidad(), d.getPrecioVenta(), d.getSubtotal() };
			modeloCarrito.addRow(f);
		}
	}
	
	// RF37: Computar en tiempo real Subtotal, IGV e Importe Bruto
	private void calcularTotalesMatematicos() {
		double totalBruto = 0;
		for (DetalleVenta d : listaCarrito) {
			totalBruto += d.getSubtotal();
		}
		double subtotal = totalBruto / 1.18;
		double igv = totalBruto - subtotal;
		
		lblSubtotal.setText(String.format("%.2f", subtotal));
		lblIgv.setText(String.format("%.2f", igv));
		lblTotal.setText(String.format("%.2f", totalBruto));
	}
	
	/**
	 * RF39: Ingeniería de la Persistencia Textual. Genera un archivo .txt simétrico a una factura.
	 */
	private void exportarTicketArchivoTexto(String ticket, String dni, double total, double igv) {
		File archivo = new File(ticket + ".txt");
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
			bw.write("==============================================="); bw.newLine();
			bw.write("              FERRETERÍA CENTRAL               "); bw.newLine();
			bw.write("          RUC: 20123456789 - LIMA PERÚ         "); bw.newLine();
			bw.write("==============================================="); bw.newLine();
			bw.write("Comprobante: " + ticket); bw.newLine();
			bw.write("Fecha/Hora : " + dtf.format(LocalDateTime.now())); bw.newLine();
			bw.write("Cliente DNI: " + (dni.isEmpty() ? "PÚBLICO GENERAL" : dni)); bw.newLine();
			bw.write("==============================================="); bw.newLine();
			bw.write(String.format("%-15s %-5s %-10s %-10s", "Prod", "Cant", "P.Unit", "Subt")); bw.newLine();
			bw.write("-----------------------------------------------"); bw.newLine();
			
			for (DetalleVenta d : listaCarrito) {
				String nomCorto = d.getProductoNombre().length() > 14 ? d.getProductoNombre().substring(0, 14) : d.getProductoNombre();
				bw.write(String.format("%-15s %-5d S/.%-8.2f S/.%-8.2f", nomCorto, d.getCantidad(), d.getPrecioVenta(), d.getSubtotal()));
				bw.newLine();
			}
			
			bw.write("-----------------------------------------------"); bw.newLine();
			bw.write(String.format("SUBTOTAL:                             S/.%.2f", (total - igv))); bw.newLine();
			bw.write(String.format("IGV (18%%):                            S/.%.2f", igv)); bw.newLine();			
			bw.write(String.format("TOTAL BRUTO:                          S/.%.2f", total)); bw.newLine();
			bw.write("==============================================="); bw.newLine();
			bw.write("         ¡GRACIAS POR SU PREFERENCIA!          "); bw.newLine();
			bw.write("==============================================="); bw.newLine();
		} catch (Exception e) {
			System.err.println("Error de E/S al escribir ticket: " + e.getMessage());
		}
	}
}
