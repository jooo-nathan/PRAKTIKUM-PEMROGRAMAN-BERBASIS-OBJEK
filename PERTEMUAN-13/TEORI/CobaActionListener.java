import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class CobaActionListener {
    public static void main(String[] args) {
        JFrame frame = new JFrame();

        frame.setSize(400, 300);
        frame.setTitle("Aplikasi Database Java");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setLayout(null);
        
        String[] kolom = {"NIM", "Nama"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);
        
        
        
        JTable tabel = new JTable(model);
        tabel.setBounds(30, 170, 210, 75);
        frame.add(tabel);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(30, 170, 210, 75);
        frame.add(scrollPane);

        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("View");
        
        btnEdit.setBounds(250, 170, 100, 30);
        btnView.setBounds(250, 210, 100, 30);
        
        
        
        JLabel lbNIM = new JLabel("NIM");
        lbNIM.setBounds(30, 30, 100, 25);
        frame.add(lbNIM);

        JLabel lbNama = new JLabel("Nama");
        lbNama.setBounds(30, 65, 100, 25);
        frame.add(lbNama);
        
        JTextField txtNIM = new JTextField();
        txtNIM.setBounds(140, 30, 210, 25);
        frame.add(txtNIM);
        
        JTextField txtNama = new JTextField();
        txtNama.setBounds(140, 65, 210, 25);
        frame.add(txtNama);
        
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        
        btnCreate.setBounds(30, 120, 100, 30);
        btnUpdate.setBounds(140, 120, 100, 30);
        btnDelete.setBounds(250, 120, 100, 30);

        btnEdit.addActionListener(e -> {
            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        });

        btnView.addActionListener(e -> {
            btnCreate.setEnabled(true);
            btnUpdate.setEnabled(false);
            btnDelete.setEnabled(false);
        });

        btnCreate.addActionListener(e -> {

            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();
    
            if (nim.isEmpty() || nama.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "NIM dan Nama harus diisi!");
                return;
            }
            
            try {
                Integer.parseInt(nim);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "NIM harus berupa angka!");
                return;
            }

            // model.addRow(new Object[]{nim, nama});

        });
        
        model = new DefaultTableModel(kolom, 0) {
            @Override 
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        //tabel = new JTable(model);
        

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);
        
        frame.setVisible(true);
        
    }
}
