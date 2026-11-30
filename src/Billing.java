import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Billing extends javax.swing.JFrame {

    // para ma-check kung may duplicate na
    ArrayList<String> patientNames = new ArrayList<>();
    // pang-hawak sa compute para ma-save sa receipt
    double computedTotal = 0;
    double computedDeduction = 0;
    double computedNet = 0;
    int computedDays = 0;

    public Billing() {
        initComponents();
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        loadPatientsToComboBox();
    }

    // load lahat ng patient sa dropdown
    private void loadPatientsToComboBox() {
        cmbPatient.removeAllItems();
        cmbPatient.addItem("Select Patient");
        patientNames.clear();

        try {
            BufferedReader br = new BufferedReader(new FileReader("patients.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Patient Name:")) {
                    String name = line.replace("Patient Name:", "").trim();
                    cmbPatient.addItem(name);
                    patientNames.add(name);
                }
            }
            br.close();
        } catch (IOException e) {
            // pag wala pang file, okay lang, wag mag error
        }
    }

    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtPatientName = new javax.swing.JTextField();
        txtDoctorFee = new javax.swing.JTextField();
        txtRoomRate = new javax.swing.JTextField();
        txtDiagnosis = new javax.swing.JTextField();
        txtAdmitDate = new javax.swing.JTextField();
        btnClearAll = new javax.swing.JButton();
        btnSavePatient = new javax.swing.JButton();
        txtPharmacyFee = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        txtDischargeDate = new javax.swing.JTextField();
        btnComputeBill = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        txtPhilHealthDeduction = new javax.swing.JTextField();
        txtDiscount = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtTotal = new javax.swing.JTextArea();
        btnSaveReceipt = new javax.swing.JButton();
        cmbPatient = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnPatientReport = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Patient Name");
        txtPatientName.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));

        txtDoctorFee.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtRoomRate.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtDiagnosis.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtAdmitDate.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));

        btnClearAll.setBackground(new java.awt.Color(255, 255, 255));
        btnClearAll.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnClearAll.setForeground(new java.awt.Color(102, 102, 102));
        btnClearAll.setText("CLEAR ALL");
        btnClearAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearAllActionPerformed(evt);
            }
        });

        btnSavePatient.setBackground(new java.awt.Color(0, 105, 255));
        btnSavePatient.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnSavePatient.setForeground(new java.awt.Color(255, 255, 255));
        btnSavePatient.setText("SAVE PATIENT");
        btnSavePatient.setBorder(null);
        btnSavePatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSavePatientActionPerformed(evt);
            }
        });

        txtPharmacyFee.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Diagnosis");
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Admit Date (MM/dd/yy)");
        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Room Rate/day");
        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Doctor Fee");
        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Pharmacy Fee");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        txtDischargeDate.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));

        btnComputeBill.setBackground(new java.awt.Color(0, 105, 255));
        btnComputeBill.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnComputeBill.setForeground(new java.awt.Color(255, 255, 255));
        btnComputeBill.setText("COMPUTE BILL");
        btnComputeBill.setBorder(null);
        btnComputeBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComputeBillActionPerformed(evt);
            }
        });

        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("SELECT ADMITTED PATIENT");
        txtPhilHealthDeduction.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        txtDiscount.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.gray));
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("DISCHARGE DATE");
        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 10));
        jLabel12.setForeground(new java.awt.Color(102, 102, 102));
        jLabel12.setText("(MM/dd/yy)");
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("PHILHEALTH DEDUCTION");

        txtTotal.setColumns(20);
        txtTotal.setRows(5);
        txtTotal.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.lightGray, null));
        jScrollPane1.setViewportView(txtTotal);

        btnSaveReceipt.setBackground(new java.awt.Color(0, 105, 255));
        btnSaveReceipt.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnSaveReceipt.setForeground(new java.awt.Color(255, 255, 255));
        btnSaveReceipt.setText("SAVE RECEIPT");
        btnSaveReceipt.setBorder(null);
        btnSaveReceipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveReceiptActionPerformed(evt);
            }
        });

        cmbPatient.setBackground(new java.awt.Color(255, 255, 255));
        cmbPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPatientActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 28));
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("BILLING");
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 16));
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("DISCHARGE & BILLING COMPUTATION");

        btnPatientReport.setBackground(new java.awt.Color(0, 105, 255));
        btnPatientReport.setFont(new java.awt.Font("Segoe UI", 1, 16));
        btnPatientReport.setForeground(new java.awt.Color(255, 255, 255));
        btnPatientReport.setText("PATIENT REPORT");
        btnPatientReport.setBorder(null);
        btnPatientReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPatientReportActionPerformed(evt);
            }
        });

        // layout - ginaya ko lang sa dati para di masira design
        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtRoomRate, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(txtDoctorFee, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(txtPatientName))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtPharmacyFee)
                            .addComponent(txtDiagnosis, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnSavePatient, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtAdmitDate))))
                    .addComponent(jLabel3)
                    .addComponent(jLabel7))
                .addGap(9, 9, 9))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPatientName, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiagnosis, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAdmitDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRoomRate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDoctorFee, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPharmacyFee, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSavePatient, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearAll, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(10, 10, 10)
                        .addComponent(jLabel12))
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                    .addComponent(cmbPatient, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDischargeDate))
                .addGap(99, 99, 99)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtPhilHealthDeduction, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnComputeBill, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSaveReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(jLabel9))
                .addGap(6, 6, 6)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPhilHealthDeduction, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12))
                .addGap(6, 6, 6)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDischargeDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnComputeBill, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnSaveReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addGap(657, 657, 657)
                            .addComponent(btnPatientReport, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(52, 52, 52))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(btnPatientReport, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(6, 6, 6)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77))
        );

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

    // SAVE PATIENT BUTTON
    private void btnSavePatientActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtPatientName.getText().trim().equals("") || txtDiagnosis.getText().trim().equals("") || txtAdmitDate.getText().trim().equals("")
            || txtRoomRate.getText().trim().equals("") || txtDoctorFee.getText().trim().equals("") || txtPharmacyFee.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Please fill out all fields.");
            return;
        }

        String name = txtPatientName.getText().trim();

        // check duplicate - galing sa file na mismo
        if (patientNames.contains(name)) {
            JOptionPane.showMessageDialog(this, "This patient already exists.");
            return;
        }

        try {
            FileWriter writer = new FileWriter("patients.txt", true);
            writer.write("Patient Name: " + name + "\n");
            writer.write("Diagnosis: " + txtDiagnosis.getText().trim() + "\n");
            writer.write("Admit Date: " + txtAdmitDate.getText().trim() + "\n");
            writer.write("Room Rate: " + txtRoomRate.getText().trim() + "\n");
            writer.write("Doctor Fee: " + txtDoctorFee.getText().trim() + "\n");
            writer.write("Pharmacy Fee: " + txtPharmacyFee.getText().trim() + "\n");
            // para mabasa ng PatientReport kahit di pa na-discharge
            writer.write("Discharge Date: \n");
            writer.write("Discount: 0\n");
            writer.write("Total: 0\n");
            writer.write("-----------------------------------\n");
            writer.close();

            loadPatientsToComboBox();
            JOptionPane.showMessageDialog(this, "Patient record saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file");
        }
    }

    // CLEAR ALL
    private void btnClearAllActionPerformed(java.awt.event.ActionEvent evt) {
        txtPatientName.setText("");
        txtDiagnosis.setText("");
        txtAdmitDate.setText("");
        txtRoomRate.setText("");
        txtDoctorFee.setText("");
        txtPharmacyFee.setText("");
        txtDischargeDate.setText("");
        txtPhilHealthDeduction.setText("");
        txtDiscount.setText("");
        txtTotal.setText("");
        cmbPatient.setSelectedIndex(0);
    }

    // COMPUTE BILL
    private void btnComputeBillActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtRoomRate.getText().trim().equals("") || txtDoctorFee.getText().trim().equals("") || txtPharmacyFee.getText().trim().equals("")
            || txtAdmitDate.getText().trim().equals("") || txtDischargeDate.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Please enter all billing information.");
            return;
        }

        try {
            // MM/dd/yy format - hal. 11/01/26
            DateTimeFormatter format = DateTimeFormatter.ofPattern("MM/dd/yy");
            LocalDate admit = LocalDate.parse(txtAdmitDate.getText().trim(), format);
            LocalDate discharge = LocalDate.parse(txtDischargeDate.getText().trim(), format);

            long days = ChronoUnit.DAYS.between(admit, discharge);
            if (days <= 0) {
                days = 1; // kahit same day, 1 day pa rin
            }
            computedDays = (int) days;

            double roomRate = Double.parseDouble(txtRoomRate.getText().trim());
            double doctorFee = Double.parseDouble(txtDoctorFee.getText().trim());
            double pharmacyFee = Double.parseDouble(txtPharmacyFee.getText().trim());

            double roomTotal = roomRate * computedDays;
            double doctorTotal = doctorFee * computedDays;
            double total = roomTotal + doctorTotal + pharmacyFee;

            // PhilHealth = 20% lang muna
            double deduction = total * 0.20;
            double net = total - deduction;

            computedTotal = total;
            computedDeduction = deduction;
            computedNet = net;

            txtPhilHealthDeduction.setText(String.format("%.2f", deduction));
            txtDiscount.setText(String.format("%.2f", deduction));

            txtTotal.setText("\nBILL BREAKDOWN\n\n"
                + "Days Stayed: " + computedDays + "\n\n"
                + "Room Rate (" + computedDays + " days): P" + String.format("%.2f", roomTotal) + "\n"
                + "Doctor Fee (" + computedDays + " days): P" + String.format("%.2f", doctorTotal) + "\n"
                + "Pharmacy Fee: P" + String.format("%.2f", pharmacyFee) + "\n\n"
                + "Total: P" + String.format("%.2f", total) + "\n\n"
                + "PHILHEALTH DEDUCTION / DISCOUNT:\nP" + String.format("%.2f", deduction) + "\n\n"
                + "NET AMOUNT DUE:\nP" + String.format("%.2f", net));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Check your dates and numbers. Use MM/dd/yy like 11/01/26");
        }
    }

    // SAVE RECEIPT - dito na rin ina-update yung patients.txt
    private void btnSaveReceiptActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtTotal.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Please compute the bill first.");
            return;
        }

        try {
            // 1. save receipt file
            FileWriter writer = new FileWriter("Receipt.txt", true);
            writer.write("PATIENT BILLING RECEIPT\n");
            writer.write("=================================\n");
            writer.write("Patient Name: " + txtPatientName.getText() + "\n");
            writer.write("Diagnosis: " + txtDiagnosis.getText() + "\n");
            writer.write("Admit Date: " + txtAdmitDate.getText() + "\n");
            writer.write("Discharge Date: " + txtDischargeDate.getText() + "\n\n");
            writer.write("PhilHealth Deduction: " + txtPhilHealthDeduction.getText() + "\n");
            writer.write("Discount: " + txtDiscount.getText() + "\n\n");
            writer.write(txtTotal.getText() + "\n");
            writer.write("=================================\n\n");
            writer.close();

            // 2. update din yung patients.txt para makita sa PatientReport
            updatePatientFile();

            JOptionPane.showMessageDialog(this, "Receipt saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving receipt.");
        }
    }

    // pang update ng isang patient lang sa patients.txt
    private void updatePatientFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("patients.txt"));
            String all = "";
            String line;
            String currentName = "";
            String block = "";
            boolean found = false;

            // basahin lahat, tapos buuin ulit
            ArrayList<String> blocks = new ArrayList<>();
            String tempBlock = "";

            while ((line = br.readLine()) != null) {
                if (line.startsWith("Patient Name:")) {
                    if (!tempBlock.equals("")) {
                        blocks.add(tempBlock);
                    }
                    tempBlock = line + "\n";
                } else {
                    tempBlock += line + "\n";
                }
            }
            if (!tempBlock.equals("")) {
                blocks.add(tempBlock);
            }
            br.close();

            // hanapin yung patient na to, palitan yung Discharge, Discount, Total nya
            FileWriter writer = new FileWriter("patients.txt", false);
            for (String b : blocks) {
                if (b.contains("Patient Name: " + txtPatientName.getText().trim())) {
                    // gawa ng bagong block na kumpleto
                    writer.write("Patient Name: " + txtPatientName.getText().trim() + "\n");
                    writer.write("Diagnosis: " + txtDiagnosis.getText().trim() + "\n");
                    writer.write("Admit Date: " + txtAdmitDate.getText().trim() + "\n");
                    writer.write("Room Rate: " + txtRoomRate.getText().trim() + "\n");
                    writer.write("Doctor Fee: " + txtDoctorFee.getText().trim() + "\n");
                    writer.write("Pharmacy Fee: " + txtPharmacyFee.getText().trim() + "\n");
                    writer.write("Discharge Date: " + txtDischargeDate.getText().trim() + "\n");
                    writer.write("Discount: " + txtDiscount.getText().trim() + "\n");
                    writer.write("Total: " + String.format("%.2f", computedNet) + "\n");
                    writer.write("-----------------------------------\n");
                } else {
                    writer.write(b);
                }
            }
            writer.close();
        } catch (Exception e) {
            // pag nag error, okay lang, naka save na yung receipt
        }
    }

    private void btnPatientReportActionPerformed(java.awt.event.ActionEvent evt) {
        PatientReport report = new PatientReport();
        report.setVisible(true);
        this.dispose();
    }

    private void cmbPatientActionPerformed(java.awt.event.ActionEvent evt) {
        if (cmbPatient.getSelectedItem() == null) {
            return;
        }
        String selected = cmbPatient.getSelectedItem().toString();
        if (selected.equals("Select Patient")) {
            return;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader("patients.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.equals("Patient Name: " + selected)) {
                    txtPatientName.setText(selected);
                    // sunod sunod lang yung basa, same order sa pag save
                    String diag = br.readLine();
                    if (diag != null) txtDiagnosis.setText(diag.replace("Diagnosis:", "").trim());
                    String admit = br.readLine();
                    if (admit != null) txtAdmitDate.setText(admit.replace("Admit Date:", "").trim());
                    String room = br.readLine();
                    if (room != null) txtRoomRate.setText(room.replace("Room Rate:", "").trim());
                    String doc = br.readLine();
                    if (doc != null) txtDoctorFee.setText(doc.replace("Doctor Fee:", "").trim());
                    String pharm = br.readLine();
                    if (pharm != null) txtPharmacyFee.setText(pharm.replace("Pharmacy Fee:", "").trim());
                    break;
                }
            }
            br.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading patient information.");
        }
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
                new Billing().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnClearAll;
    private javax.swing.JButton btnComputeBill;
    private javax.swing.JButton btnPatientReport;
    private javax.swing.JButton btnSavePatient;
    private javax.swing.JButton btnSaveReceipt;
    private javax.swing.JComboBox<String> cmbPatient;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAdmitDate;
    private javax.swing.JTextField txtDiagnosis;
    private javax.swing.JTextField txtDischargeDate;
    private javax.swing.JTextField txtDiscount;
    private javax.swing.JTextField txtDoctorFee;
    private javax.swing.JTextField txtPatientName;
    private javax.swing.JTextField txtPharmacyFee;
    private javax.swing.JTextField txtPhilHealthDeduction;
    private javax.swing.JTextField txtRoomRate;
    private javax.swing.JTextArea txtTotal;
}