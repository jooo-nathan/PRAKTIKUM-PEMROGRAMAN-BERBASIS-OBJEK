import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class CobaJTableJScrollPane {
    public static void main(String[] args) {

        // JFRAME
        JFrame frame = new JFrame();

        frame.setSize(400, 300);
        frame.setTitle("Aplikasi Database Java");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setLayout(null);

        // JTABLE DAN JSCROLLPANE
        String[] kolom = {"NIM", "Nama", "Kelas"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);
        JTable tabel = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(30, 170, 210, 75);
        frame.add(scrollPane);

        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("View");

        btnEdit.setBounds(250, 170, 100, 30);
        btnView.setBounds(250, 210, 100, 30);

        // JLABEL
        JLabel lbNIM = new JLabel("NIM");
        lbNIM.setBounds(30, 30, 100, 25);
        frame.add(lbNIM);

        JLabel lbNama = new JLabel("Nama");
        lbNama.setBounds(30, 65, 100, 25);
        frame.add(lbNama);
        
        //JTEXTFIELD
        JTextField txtNIM = new JTextField();
        txtNIM.setBounds(140, 30, 210, 25);
        frame.add(txtNIM);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(140, 65, 210, 25);
        frame.add(txtNama);
        
        // JBUTTON
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(30, 120, 100, 30);
        btnUpdate.setBounds(140, 120, 100, 30);
        btnDelete.setBounds(250, 120, 100, 30);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);

        frame.setVisible(true);

    }
}
