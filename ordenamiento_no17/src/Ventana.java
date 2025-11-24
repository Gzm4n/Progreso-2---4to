import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JList lstNomina;
    private JButton btnOrdenar;
    private JButton btnSalario;
    private JLabel lblSumar;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtPuesto;
    private JTextField txtSueldo;
    private JTextField txtBonificacion;
    private JTextField txtRetencion;
    private JButton btnAgregar;
    private JButton btnLimpiar;
    private JButton btnEliminar;

    Empresa empresa = new Empresa(new OrdenInsercion());

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public void errorInt(int i) throws Exception{
        if(i==0){
            throw new Exception("Error: Valor ingresado incorrectamente");
        }
    }

    public void errorFloat(float f) throws Exception{
        if(f==0.0f){
            throw new Exception("Error: Valor ingresado incorrectamente");
        }
    }

    public void llenarJlist() {
        DefaultListModel dlm = new DefaultListModel();
        for (Empleado e : empresa.getNomina()) {
            dlm.addElement(e);
        }
        lstNomina.setModel(dlm);
    }

    public Ventana() {

        llenarJlist();

        lblSumar.setText("Suma de salarios, empleados ID impar: " + empresa.suma(0));

        btnOrdenar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                empresa.ordenarId();
                llenarJlist();
            }
        });

        btnSalario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                empresa.ordenarSueldo();
                llenarJlist();
            }
        });
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int codigo = Integer.parseInt(txtCodigo.getText());
                try{
                    errorInt(codigo);
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Codigo " + ex.getMessage());
                    return;
                }
                String nombre = txtNombre.getText();
                String puesto = txtPuesto.getText();
                float sueldo = Float.parseFloat(txtSueldo.getText());
                try{
                    errorFloat(sueldo);
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Sueldo " + ex.getMessage());
                    return;
                }
                float bonificacion = Float.parseFloat(txtBonificacion.getText());
                try{
                    errorFloat(bonificacion);
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Bonificacion " + ex.getMessage());
                    return;
                }
                float retencion = Float.parseFloat(txtRetencion.getText());
                try{
                    errorFloat(retencion);
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null, "Retencion: " + ex.getMessage());
                    return;
                }
                Empleado e1 = new Empleado(codigo, nombre, puesto, sueldo, bonificacion, retencion);
                empresa.agregar(e1);
                JOptionPane.showMessageDialog(null, "Empleado agregado");
                llenarJlist();
            }
        });
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//
                if(lstNomina.getSelectedValue()==null){
                    JOptionPane.showMessageDialog(null, "No hay ningun empleado seleccionado");
                    return;
                }

//              empresa.getNomina().remove(lstNomina.getSelectedIndex());
//              JOptionPane.showMessageDialog(null, "Empleado eliminado");
//              llenarJlist();

                empresa.getNomina().remove((Empleado) lstNomina.getSelectedValue());
                JOptionPane.showMessageDialog(null, "Empleado eliminado");
                llenarJlist();

//               if (lstNomina.getSelectedIndex() != -1){
//                    Empleado aux = null;
//                    Empleado e1 = empresa.getNomina().get(lstNomina.getSelectedIndex());
//                    for (Empleado empleado : empresa.getNomina()) {
//                        if (empleado.getCodigo()==e1.getCodigo()){
//                            aux=empleado;
//                        }
//                    }
//                    if (empresa.getNomina().remove(aux)){
//                        JOptionPane.showMessageDialog(null, "Empleado eliminado");
//                        llenarJlist();
//                    } else JOptionPane.showMessageDialog(null, "No se pudo eliminar el empleado");
//                } else JOptionPane.showMessageDialog(null, "No hay ningun empleado seleccionado");

            }
        });
    }
}
