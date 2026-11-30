import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.GroupLayout.Alignment;
import javax.swing.GroupLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.LayoutStyle.ComponentPlacement;

public class PatientReport extends javax.swing.JFrame {

    public PatientReport() {
        initComponents();
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        // pag bukas pa lang, labas na agad lahat
        loadAllPatients();
    }

    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        txtPatientInitial = new javax.swing.JTextField();
        lblPatientInitial = new javax.swing.JLabel();
        txtFrom = new javax.swing.JTextField();
        txtTo = new javax.swing.JTextField();
        lblAdmissionDate = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnClearAll = new javax.swing.JButton();
        lblBillingTitle = new javax.swing.JLabel();
        btnPatientReport = new javax.swing.JButton();
        lblBillingHistory = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBillingHistory = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPatientInitial.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        lblPatientInitial.setFont(new java.awt.Font("Segoe UI", 0, 16));
        lblPatientInitial.setForeground(new java.awt.Color(102, 102, 102));
        lblPatientInitial.setText("Patient Initial");

        txtFrom.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtTo.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        lblAdmissionDate.setFont(new java.awt.Font("Segoe UI", 0, 16));
        lblAdmissionDate.setForeground(new java.awt.Color(102, 102, 102));
        lblAdmissionDate.setText("Admission Date");

        btnSearch.setBackground(new java.awt.Color(0, 105, 255));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("SEARCH");
        btnSearch.setBorder(null);
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnClearAll.setBackground(new java.awt.Color(255, 255, 255));
        btnClearAll.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnClearAll.setForeground(new java.awt.Color(102, 102, 102));
        btnClearAll.setText("CLEAR ALL");
        btnClearAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearAllActionPerformed(evt);
            }
        });

        lblBillingTitle.setFont(new java.awt.Font("Segoe UI", 0, 28));
        lblBillingTitle.setForeground(new java.awt.Color(102, 102, 102));
        lblBillingTitle.setText("BILLING");

        btnPatientReport.setBackground(new java.awt.Color(255, 255, 255));
        btnPatientReport.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnPatientReport.setForeground(new java.awt.Color(0, 105, 255));
        btnPatientReport.setText("GO BACK TO BILLING");
        btnPatientReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPatientReportActionPerformed(evt);
            }
        });

        lblBillingHistory.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblBillingHistory.setForeground(new java.awt.Color(102, 102, 102));
        lblBillingHistory.setText("PATIENT INFORMATION & BILLING HISTORY");

        tblBillingHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Patient Name", "Admit", "Discharge", "Room", "Doctor Fee", "Pharmacy", "Discount", "Total" }
        ));
        tblBillingHistory.setRowHeight(30);
        tblBillingHistory.setFont(new java.awt.Font("Segoe UI", 1, 16));
        jScrollPane2.setViewportView(tblBillingHistory);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2Layout.setHorizontalGroup(
        	jPanel2Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel2Layout.createSequentialGroup()
        			.addGap(25)
        			.addGroup(jPanel2Layout.createParallelGroup(Alignment.LEADING)
        				.addComponent(txtPatientInitial, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)
        				.addComponent(lblPatientInitial)
        				.addComponent(btnSearch, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE))
        			.addGap(55)
        			.addGroup(jPanel2Layout.createParallelGroup(Alignment.LEADING)
        				.addComponent(txtFrom, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)
        				.addComponent(lblAdmissionDate)
        				.addComponent(btnClearAll, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE))
        			.addGap(28)
        			.addComponent(txtTo, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap(346, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
        	jPanel2Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel2Layout.createSequentialGroup()
        			.addContainerGap()
        			.addGroup(jPanel2Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblPatientInitial)
        				.addComponent(lblAdmissionDate))
        			.addGap(5)
        			.addGroup(jPanel2Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(txtPatientInitial, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
        				.addComponent(txtFrom, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
        				.addComponent(txtTo, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE))
        			.addGap(34)
        			.addGroup(jPanel2Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(btnSearch, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
        				.addComponent(btnClearAll, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
        			.addGap(17))
        );
        jPanel2.setLayout(jPanel2Layout);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1Layout.setHorizontalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(43)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        				.addGroup(jPanel1Layout.createSequentialGroup()
        					.addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 638, GroupLayout.PREFERRED_SIZE)
        					.addContainerGap())
        				.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        					.addGroup(jPanel1Layout.createSequentialGroup()
        						.addComponent(lblBillingHistory)
        						.addContainerGap())
        					.addGroup(jPanel1Layout.createSequentialGroup()
        						.addGroup(jPanel1Layout.createParallelGroup(Alignment.TRAILING)
        							.addGroup(jPanel1Layout.createSequentialGroup()
        								.addComponent(lblBillingTitle)
        								.addGap(620)
        								.addComponent(btnPatientReport, GroupLayout.PREFERRED_SIZE, 199, GroupLayout.PREFERRED_SIZE)
        								.addGap(30))
        							.addComponent(jPanel2, GroupLayout.DEFAULT_SIZE, 905, Short.MAX_VALUE))
        						.addGap(52)))))
        );
        jPanel1Layout.setVerticalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(13)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.TRAILING)
        				.addComponent(lblBillingTitle)
        				.addComponent(btnPatientReport, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
        			.addGap(13)
        			.addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, 153, GroupLayout.PREFERRED_SIZE)
        			.addGap(73)
        			.addComponent(lblBillingHistory)
        			.addPreferredGap(ComponentPlacement.RELATED)
        			.addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 206, GroupLayout.PREFERRED_SIZE)
        			.addGap(338))
        );
        jPanel1.setLayout(jPanel1Layout);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }

    // pang load lahat pag bukas pa lang - kaya kahit di ka mag search, makikita mo na
    private void loadAllPatients() {
        DefaultTableModel model = (DefaultTableModel) tblBillingHistory.getModel();
        model.setRowCount(0);
        try {
            BufferedReader br = new BufferedReader(new FileReader("patients.txt"));
            String line;
            String name = "", admit = "", discharge = "", room = "", doctor = "", pharm = "", discount = "", total = "";
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("Patient Name:")) name = line.replace("Patient Name:", "").trim();
                if (line.startsWith("Admit Date:")) admit = line.replace("Admit Date:", "").trim();
                if (line.startsWith("Discharge Date:")) discharge = line.replace("Discharge Date:", "").trim();
                if (line.startsWith("Room Rate:")) room = line.replace("Room Rate:", "").trim();
                if (line.startsWith("Doctor Fee:")) doctor = line.replace("Doctor Fee:", "").trim();
                if (line.startsWith("Pharmacy Fee:")) pharm = line.replace("Pharmacy Fee:", "").trim();
                if (line.startsWith("Discount:")) discount = line.replace("Discount:", "").trim();
                if (line.startsWith("Total:")) total = line.replace("Total:", "").trim();
                if (line.startsWith("---")) {
                    if (!name.equals("")) {
                        if (discharge.equals("")) discharge = "-";
                        if (discount.equals("")) discount = "0";
                        if (total.equals("")) total = "0";
                        model.addRow(new Object[]{name, admit, discharge, room, doctor, pharm, discount, total});
                    }
                    name = ""; admit = ""; discharge = ""; room = "";
                    doctor = ""; pharm = ""; discount = ""; total = "";
                }
            }
            br.close();
        } catch (Exception e) {
            // pag wala pang file, wag mag error, blank lang muna
        }
    }

    // SEARCH - pang filter lang, hindi na siya yung bumubuhay sa table
    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        // pag blank lahat, pakita ulit lahat
        if (txtPatientInitial.getText().trim().equals("") && txtFrom.getText().trim().equals("") && txtTo.getText().trim().equals("")) {
            loadAllPatients();
            return;
        }
        if (txtPatientInitial.getText().trim().equals("") || txtFrom.getText().trim().equals("") || txtTo.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Please fill out all fields.");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tblBillingHistory.getModel();
        model.setRowCount(0);

        String initial = txtPatientInitial.getText().trim().toLowerCase();
        String from = ayosDate(txtFrom.getText().trim());
        String to = ayosDate(txtTo.getText().trim());

        try {
            BufferedReader br = new BufferedReader(new FileReader("patients.txt"));
            String line;
            String name = "", admit = "", discharge = "", room = "", doctor = "", pharm = "", discount = "", total = "";
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("Patient Name:")) name = line.replace("Patient Name:", "").trim();
                if (line.startsWith("Admit Date:")) admit = ayosDate(line.replace("Admit Date:", "").trim());
                if (line.startsWith("Discharge Date:")) discharge = line.replace("Discharge Date:", "").trim();
                if (line.startsWith("Room Rate:")) room = line.replace("Room Rate:", "").trim();
                if (line.startsWith("Doctor Fee:")) doctor = line.replace("Doctor Fee:", "").trim();
                if (line.startsWith("Pharmacy Fee:")) pharm = line.replace("Pharmacy Fee:", "").trim();
                if (line.startsWith("Discount:")) discount = line.replace("Discount:", "").trim();
                if (line.startsWith("Total:")) total = line.replace("Total:", "").trim();
                if (line.startsWith("---")) {
                    if (!name.equals("")) {
                        boolean tugmaName = name.toLowerCase().startsWith(initial);
                        boolean tugmaDate = true;
                        if (!admit.equals("")) {
                            if (!(admit.compareTo(from) >= 0 && admit.compareTo(to) <= 0)) {
                                tugmaDate = false;
                            }
                        }
                        if (tugmaName && tugmaDate) {
                            if (discharge.equals("")) discharge = "-";
                            if (discount.equals("")) discount = "0";
                            if (total.equals("")) total = "0";
                            model.addRow(new Object[]{name, admit, discharge, room, doctor, pharm, discount, total});
                        }
                    }
                    name = ""; admit = ""; discharge = ""; room = "";
                    doctor = ""; pharm = ""; discount = ""; total = "";
                }
            }
            br.close();
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No matching patient found.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No patients.txt found. Save a patient in Billing first.");
        }
    }

    // para kahit 2026 yung ilagay mo, gagawin ko 26 para magtugma
    private String ayosDate(String date) {
        date = date.trim();
        if (date.length() > 8) {
            String dulo = date.substring(date.length() - 2);
            String una = date.substring(0, 6);
            return una + dulo;
        }
        return date;
    }

    private void btnClearAllActionPerformed(java.awt.event.ActionEvent evt) {
        txtPatientInitial.setText("");
        txtFrom.setText("");
        txtTo.setText("");
        loadAllPatients();
    }

    private void btnPatientReportActionPerformed(java.awt.event.ActionEvent evt) {
        Billing b = new Billing();
        b.setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PatientReport().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnClearAll;
    private javax.swing.JButton btnPatientReport;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblBillingHistory;
    private javax.swing.JLabel lblAdmissionDate;
    private javax.swing.JLabel lblBillingHistory;
    private javax.swing.JLabel lblBillingTitle;
    private javax.swing.JLabel lblPatientInitial;
    private javax.swing.JTextField txtFrom;
    private javax.swing.JTextField txtPatientInitial;
    private javax.swing.JTextField txtTo;
}