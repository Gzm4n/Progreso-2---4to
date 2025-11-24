import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel main;
    private JPanel panelList;
    private JPanel panelIngreso;
    private JTextField txtId;
    private JTextField txtNombre;
    private JComboBox cboPosicion;
    private JSpinner spRendimiento;
    private JLabel lblNombre;
    private JLabel lblId;
    private JLabel lblPosicion;
    private JLabel lblRendimiento;
    private JButton btnEditar;
    private JButton btnAgregar;
    private JList lstEquipo;
    private JButton btnMostrar;

    int codigo=0;
 Equipo equipo1=new Equipo();

    public Ventana() {
        spRendimiento.setModel(new SpinnerNumberModel(10, 1, 20, 1)); //bare in mind


        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id=Integer.parseInt(txtId.getText());
                String nombre=txtNombre.getText();
                String pos=cboPosicion.getSelectedItem().toString();
                int rend=Integer.parseInt(spRendimiento.getValue().toString());

                if (id<=codigo){
                    JOptionPane.showMessageDialog(null,"ID no válido");
                    txtId.setText("");
                } else {
                    Jugador jugador = new Jugador(id, nombre, pos, rend);
                    equipo1.addJugador(jugador);
                    JOptionPane.showMessageDialog(null,"Jugador agregado");
                    codigo=id;
                }


            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id=Integer.parseInt(txtId.getText());
                String nombre=txtNombre.getText();
                String pos=cboPosicion.getSelectedItem().toString();
                int rend=Integer.parseInt(spRendimiento.getValue().toString());

                Jugador jEditar=new Jugador(id,nombre,pos,rend);
                if (equipo1.editar(id,jEditar)){
                    JOptionPane.showMessageDialog(null,"Jugador editado, muestre los datos");
                }else{
                    JOptionPane.showMessageDialog(null,"Jugador no encontrado");
                }
            }
        });
        lstEquipo.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(lstEquipo.getSelectedIndex()!=-1){
                    int indice=lstEquipo.getSelectedIndex();
                    Jugador seleccionado=equipo1.todos().get(indice);
                    txtId.setText(""+seleccionado.getId());
                    txtNombre.setText(seleccionado.getNombre());
                    cboPosicion.setSelectedItem(seleccionado.getPosicion());
                    spRendimiento.setValue(seleccionado.getRendimiento());
                }
            }
        });
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DefaultListModel modelo=new DefaultListModel();
                for (Jugador jugador:equipo1.todos()){
                    modelo.addElement(jugador);
                }
                lstEquipo.setModel(modelo);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
