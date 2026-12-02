package vista;

import modelo.*;
import persistencia.ConexionBD;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaCafeteria extends JFrame {
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JComboBox<String> cmbCategoria;
    private JCheckBox chkExtra;
    private JButton btnCalcular;
    private JTextArea txtResultado;

    public VentanaCafeteria() {
        setTitle("Sistema de Descuentos - Cafetería");
        setSize(480, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 8, 8));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelFormulario.add(new JLabel("Nombre del Producto:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Categoría:"));
        cmbCategoria = new JComboBox<>(new String[]{"Bebida", "Comida"});
        panelFormulario.add(cmbCategoria);

        panelFormulario.add(new JLabel("Característica:"));
        chkExtra = new JCheckBox("¿Bebida fría? / ¿Requiere cubiertos?");
        panelFormulario.add(chkExtra);

        panelFormulario.add(new JLabel("Monto del Pedido ($):"));
        txtPrecio = new JTextField();
        panelFormulario.add(txtPrecio);

        panelFormulario.add(new JLabel(""));
        btnCalcular = new JButton("Aplicar Descuento");
        panelFormulario.add(btnCalcular);

        add(panelFormulario, BorderLayout.NORTH);

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtResultado.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        txtResultado.setText(ConexionBD.conectar() + "\n==========================================\n");

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                procesarPedido();
            }
        });
    }

    private void procesarPedido() {
        try {
            String nombre = txtNombre.getText().trim();
            double precioBase = Double.parseDouble(txtPrecio.getText().trim());

            if (nombre.isEmpty() || precioBase <= 0) {
                JOptionPane.showMessageDialog(this, "Ingresa un nombre válido y un monto mayor a 0.");
                return;
            }

            Producto producto;
            if (cmbCategoria.getSelectedItem().equals("Bebida")) {
                producto = new Bebida(nombre, precioBase, chkExtra.isSelected());
            } else {
                producto = new Comida(nombre, precioBase, chkExtra.isSelected());
            }

            ReglaDescuento reglaLambda = (monto) -> (monto >= 20000) ? monto * 0.85 : monto * 0.95;

            double totalFinal = reglaLambda.aplicarDescuento(producto.getPrecioBase());
            double descuento = producto.getPrecioBase() - totalFinal;

            txtResultado.append(String.format(
                    "Producto: %s [%s]\nMonto Base: $%.2f\nDescuento aplicado: $%.2f\nTotal a Pagar: $%.2f\n------------------------------------------\n",
                    producto.getNombre(), producto.getTipo(), producto.getPrecioBase(), descuento, totalFinal
            ));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: Ingresa un número válido en el monto.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaCafeteria().setVisible(true));
    }
}