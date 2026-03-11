package enrollmentSYS;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class EnrollmentSystem {

    private JFrame frame;
    private JTextField Name;
    private JTextField FName;
    private JTextField MName;
    private JTextField Contact;
    private JTextField Email;
    private JTextField Address;
    private JTable table;
    private JComboBox<String> Gender;
    private JComboBox<String> Strand;
    private JComboBox<String> CEmail; 
    

    private int idCounter = 1;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    EnrollmentSystem window = new EnrollmentSystem();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public EnrollmentSystem() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);
        frame.setBounds(100, 100, 1247, 583);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        // --- Labels ---
        JLabel lblNewLabel_1 = new JLabel("Student Name");
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1.setBounds(28, 105, 128, 14);
        frame.getContentPane().add(lblNewLabel_1);

        JLabel lblNewLabel_1_1_1 = new JLabel("Contact Number"); 
        lblNewLabel_1_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1_1_1.setBounds(28, 268, 150, 14); 
        frame.getContentPane().add(lblNewLabel_1_1_1);
        
        JLabel lblFatherName = new JLabel("Father's Name");
        lblFatherName.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblFatherName.setBounds(243, 268, 152, 14); 
        frame.getContentPane().add(lblFatherName);
        
        JLabel lblMotherName = new JLabel("Mother's Name");
        lblMotherName.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblMotherName.setBounds(28, 322, 166, 29); 
        frame.getContentPane().add(lblMotherName);

     
        Name = new JTextField();
        Name.setBounds(28, 120, 196, 29);
        frame.getContentPane().add(Name);
        Name.setColumns(10);
        
        FName = new JTextField();
        FName.setColumns(10);
        FName.setBounds(241, 282, 196, 29); 
        frame.getContentPane().add(FName);

        MName = new JTextField();
        MName.setColumns(10);
        MName.setBounds(28, 345, 196, 29); 
        frame.getContentPane().add(MName);

        Contact = new JTextField();
        Contact.setColumns(10);
        Contact.setBounds(28, 282, 196, 29); 
        frame.getContentPane().add(Contact);

    
        JLabel lblNewLabel_1_2 = new JLabel("Gender");
        lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1_2.setBounds(28, 212, 97, 14);
        frame.getContentPane().add(lblNewLabel_1_2);

        Gender = new JComboBox<String>();
        Gender.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 15));
        Gender.setModel(new DefaultComboBoxModel<String>(new String[] {"", "Male", "Female"}));
        Gender.setBounds(28, 225, 196, 29);
        frame.getContentPane().add(Gender);

        JLabel lblNewLabel_1_2_1 = new JLabel("Course");
        lblNewLabel_1_2_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1_2_1.setBounds(243, 322, 97, 14); 
        frame.getContentPane().add(lblNewLabel_1_2_1);

        Strand = new JComboBox<String>();
        Strand.setModel(new DefaultComboBoxModel<String>(new String[] {"", "BSIT", "BSCS", "BSIS", "BSCpE", "BSBA", "BSA", "BSMA", "BSEntrep", "BSMM", "BEEd", "BSEd", "BSN", "BSMT", "BSCE", "BSEE", "BSME", "BSECE", "BSIE", "BMA", "BSPsy", "BSTM", "BSHM"}));
        Strand.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 15));
        Strand.setBounds(241, 345, 198, 29); 
        frame.getContentPane().add(Strand);

        Email = new JTextField();
        Email.setBounds(28, 172, 196, 29);
        frame.getContentPane().add(Email);

        Address = new JTextField();
        Address.setBounds(241, 170, 196, 32);
        frame.getContentPane().add(Address);

        CEmail = new JComboBox<String>(); 
        CEmail.setModel(new DefaultComboBoxModel<String>(new String[] {"", "Single", "Married", "Divorced", "Widow"}));
        CEmail.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 15));
        CEmail.setBounds(243, 120, 196, 29); 
        frame.getContentPane().add(CEmail);

      
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(463, 11, 758, 522);
        frame.getContentPane().add(scrollPane);

        table = new JTable();
        DefaultTableModel model = new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "ID", "Student Name", "Contact No", "Gender", "Marital Status", "Course", 
                "Email", "Father's Name", "Mother's Name", "Full Address"
            }
        );
        table.setModel(model);
        scrollPane.setViewportView(table);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

      
        JButton btnExit = new JButton("EXIT");
        btnExit.setBounds(28, 450, 196, 58);
        frame.getContentPane().add(btnExit);
        btnExit.addActionListener(e -> frame.dispose());
        btnExit.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));

        JButton btnClear = new JButton("CLEAR FIELDS");
        btnClear.setBounds(243, 450, 196, 58);
        frame.getContentPane().add(btnClear);
        btnClear.addActionListener(e -> clearFields());
        btnClear.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));

        JButton btnSave = new JButton("CREATE & SAVE");
        btnSave.setBounds(28, 386, 411, 53);
        frame.getContentPane().add(btnSave);
        btnSave.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 20));
        
        JLabel lblNewLabel_1_1 = new JLabel("Status");
        lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1_1.setBounds(243, 105, 128, 14);
        frame.getContentPane().add(lblNewLabel_1_1);
        
        JLabel lblNewLabel_1_3 = new JLabel("Email");
        lblNewLabel_1_3.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1_3.setBounds(28, 160, 128, 14);
        frame.getContentPane().add(lblNewLabel_1_3);
        
        JLabel lblNewLabel_1_4 = new JLabel("Address");
        lblNewLabel_1_4.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblNewLabel_1_4.setBounds(243, 160, 128, 14);
        frame.getContentPane().add(lblNewLabel_1_4);
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Name.getText().trim().isEmpty() || Gender.getSelectedIndex() == 0 || Strand.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(frame, "Student Name, Gender, and Course are required fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

               
                model.addRow(new Object[]{
                    idCounter++,
                    Name.getText(),
                    Contact.getText(),
                    Gender.getSelectedItem(),
                    CEmail.getSelectedItem(),
                    Strand.getSelectedItem(),
                    Email.getText(),
                    FName.getText(),
                    MName.getText(),
                    Address.getText()
                });

                JOptionPane.showMessageDialog(frame, "Student successfully enrolled!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            }
        });
    }

    private void clearFields() {
        Name.setText("");
        Contact.setText("");
        FName.setText("");
        MName.setText("");
        Email.setText("");
        Address.setText("");
        Gender.setSelectedIndex(0);
        CEmail.setSelectedIndex(0);
        Strand.setSelectedIndex(0);
    }
}