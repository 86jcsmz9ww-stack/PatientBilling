
  
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import java.time.LocalDate;
import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

interface Report{
    void generateReport();
}

abstract class Patient implements Report{
    private String patientID;
    private String patientName;
    private String diagnosis;
    private LocalDate admitDate;
    private LocalDate dischargeDate;
    
    public Patient(String patientID, String patientName, String diagnosis, LocalDate admitDate, LocalDate dischargeDate){
        this.patientID = patientID;
        this.patientName = patientName;
        this.diagnosis = diagnosis;
        this.admitDate = admitDate;
        this.dischargeDate = dischargeDate;
    }
    
    public String getPatientID(){
        return patientID;
    }
    public String getpatientName(){
        return patientName;
    }
    public String getDiagnosis(){
        return diagnosis;
    }
    public LocalDate getAdmitDate(){
        return admitDate;
    }
    public LocalDate getDischargeDate(){
        return dischargeDate;
    }
    public void setPatientName(String patientName){
        this.patientName = patientName;
    }
     public void setDiagnosis(String diagnosis){
        this.diagnosis = diagnosis;
}
     public abstract String getPatientType();
         
     @Override
     public void generateReport(){
         System.out.println("Patient report generated.");
     }
}

class Inpatient extends Patient{
    public Inpatient(String patientID, String patientName, String diagnosis, LocalDate admitDate, LocalDate dischargeDate){
        super(patientID, patientName, diagnosis, admitDate, dischargeDate);       
    }

@Override
public String getPatientType(){
    return "Inpatient";
}
@Override
public void generateReport(){
    System.out.println("Inpatient report generated.");
}
}
class BillingRecord{
    private double roomFee;
    private double doctorFee;
    private double pharmacyFee;
    private double discount;
    
    public BillingRecord (double roomFee, double doctorFee, double pharmacyFee, double dicscount){
        this.roomFee = roomFee;
        this.doctorFee = doctorFee;
        this.pharmacyFee = pharmacyFee;
        this.discount = discount;       
    }
    
    public double getRoomFee(){
        return roomFee;
    }
    public double getDoctorFee(){
        return doctorFee;
    }
    public double getPharmacyFee(){
        return pharmacyFee;
    }
    public double getDiscount(){
        return discount;
    }
    public double getTotal(){
        return roomFee + doctorFee + pharmacyFee + discount;
    }
}

public class PatientReportSystem extends JFrame {
    private JTextField initialField;
    private JTextField fromField;
    private JTextField toField;
    
    private JLabel idLabel;
    private JLabel nameLabel;
    private JLabel diagnosisLabel;
    private JLabel countLabel;
    
    private JTable table;
    private DefaultTableModel model;
    
    private ArrayList<Patient> patients;
    private ArrayList<BillingRecord> bills;
    
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    
    public PatientReportSystem(){
        setTitle("Patient Report and Billing System");
        setSize(1200,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        patients = new ArrayList<>();
        bills = new ArrayList<>();
        
        loadPatientData();
        createGUI();
        displayRecords(patients);
    }
    
    private void loadPatientData(){
        patients.add(new Inpatient ("P1001", "Jasmine Nicole B. Caligua", "Pneumonia", LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 8)));
        bills.add(new BillingRecord(5100,13200,20300,10000));
        patients.add(new Inpatient("P002", "Jacob Mckay F. Anderson", "Dengue", LocalDate.of(2026, 1, 30), LocalDate.of(2026, 2, 3)));
        bills.add(new BillingRecord(5100, 15350, 11000, 8000));
    }
    
    private void createGUI(){
        setLayout(new BorderLayout(10, 10));
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
    
        JPanel header = new JPanel(new BorderLayout());
        JLabel title = new JLabel("BILLING");
        title.setFont(new Font("Arial", Font.PLAIN, 32));
        JLabel reportTitle = new JLabel("PATIENT REPORT");
        reportTitle.setFont(new Font("Arial", Font.BOLD, 20));
        reportTitle.setForeground(new Color(0, 75, 170));
        
        header.add(title,BorderLayout.WEST);
        header.add(reportTitle, BorderLayout.EAST);
        mainPanel.add(header);
        mainPanel.add(Box.createVerticalStrut(20));
        
        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBorder(BorderFactory.createTitledBorder("SEARCH PATIENT"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        initialField = new JTextField(15);
        fromField = new JTextField(15);
        toField = new JTextField(15);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        searchPanel.add(new JLabel("Patient Initial"), gbc); 
        gbc.gridx = 1;
        searchPanel.add(initialField, gbc);
        gbc.gridx = 2;
        searchPanel.add(new JLabel("Admission Date From:"), gbc);
        gbc.gridx = 3;
        searchPanel.add(fromField, gbc);
        gbc.gridx = 4;
        searchPanel.add(new JLabel("To:"), gbc);
        gbc.gridx = 5;
        searchPanel.add(toField, gbc);
    
        JButton searchButton = new JButton("SEARCH");
        searchButton.setBackground(new Color(0, 75,170));
        searchButton.setForeground( Color.WHITE);
        searchButton.addActionListener(e -> searchPatients());
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        searchPanel.add(searchButton, gbc);
        
        JButton clearButton = new JButton("CLEAR ALL");
        clearButton.addActionListener(e-> clearFields());
        
        gbc.gridx = 2;
        searchPanel.add(clearButton, gbc);
        mainPanel.add(searchPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        
        JLabel infoTitle = new JLabel("PATIENT INFORMATION AND BILLIN HISTORY");
        infoTitle.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(infoTitle);
        mainPanel.add(Box.createVerticalStrut(10));
        
        JPanel infoPanel = new JPanel(new GridLayout( 4, 2, 10, 5));

        idLabel = new JLabel(":");
        nameLabel = new JLabel(":");
        diagnosisLabel = new JLabel(":");
        countLabel = new JLabel(":");
        
        infoPanel.add(new JLabel("Patient ID"));
        infoPanel.add(idLabel);

        infoPanel.add(new JLabel("Patient Name"));
        infoPanel.add(nameLabel);

        infoPanel.add(new JLabel("Diagnosis"));
        infoPanel.add(diagnosisLabel);

        infoPanel.add(new JLabel("Admission Count"));
        infoPanel.add(countLabel);

        mainPanel.add(infoPanel);
        mainPanel.add(Box.createVerticalStrut(20));

        String[] columns = {
            "Patient Name",
            "Admit",
            "Discharge",
            "Room",
            "Doctor Fee",
            "Pharmacy",
            "Discunt",
            "Total"};
        
        model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getSelectionModel().addListSelectionListener(e-> {
            if(!e.getValueIsAdjusting()&& table.getSelectedRow() != -1){
                int row = table.convertRowIndexToModel(
                table.getSelectedRow());
            
            displayPatientInfo(patients.get(row));
        }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void displayRecords(ArrayList<Patient> records){
        model.setRowCount(0);
        for (Patient patient : records){
            int index = patients.indexOf(patient);
            BillingRecord bill = bills.get(index);
            
            Object[] row = {
                patient.getpatientName(),
                patient.getAdmitDate().format(formatter),
                patient.getDischargeDate().format(formatter),
                String.format("%, .2f", bill.getRoomFee()),
                String.format("%, .2f", bill.getDoctorFee()),
                String.format("%, .2f", bill.getPharmacyFee()),
                String.format("%, .2f", bill.getDiscount()),
                String.format("%, .2f", bill.getTotal()),
            };
            model.addRow(row);
        }
        if (!records.isEmpty()){
            table.setRowSelectionInterval(0, 0);
        }else{
            clearPatientInfo();
        }
    }
        private void displayPatientInfo(Patient patient){
            idLabel.setText(": " + patient.getPatientID());
            nameLabel.setText(": " + patient.getpatientName());
            
            int count = 0;
            for (Patient p : patients) {
            if (p.getPatientID().equals(patient.getPatientID())) {
                count++;
            }
        }
        countLabel.setText(": " + count);
    }
        
    private void clearPatientInfo() {
        idLabel.setText(":");
        nameLabel.setText(":");
        diagnosisLabel.setText(":");
        countLabel.setText(":");
    }

    private void searchPatients() {
       String initial = initialField.getText().trim().toUpperCase();
        String fromText = fromField.getText().trim();
        String toText = toField.getText().trim();
        LocalDate fromDate = null;
        LocalDate toDate = null;

        try {
            if (!fromText.isEmpty()) {
                fromDate = LocalDate.parse(fromText, formatter);
            }
            if (!toText.isEmpty()) {
                toDate = LocalDate.parse(toText, formatter);
            }
            if (fromDate != null && toDate != null
                    && fromDate.isAfter(toDate)) {
                JOptionPane.showMessageDialog(
                    this,
                    "The From date cannot be after the To date."
                );
                return;
            }
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Invalid date! Use MM/dd/yyyy format."
            );
            return;
        }
        ArrayList<Patient> results = new ArrayList<>();
        for (Patient patient : patients) {
            boolean matchesInitial = true;
            boolean matchesDate = true;

            if (!initial.isEmpty()) {
                matchesInitial = patient.getpatientName()
                    .toUpperCase().startsWith(initial);
            }
            if (fromDate != null
                    && patient.getAdmitDate().isBefore(fromDate)) {
                matchesDate = false;
            }
            if (toDate != null
                    && patient.getAdmitDate().isAfter(toDate)) {
                matchesDate = false;
            }
            if (matchesInitial && matchesDate) {
                results.add(patient);
            }
        }
        displayRecords(results);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "No patient records found."
            );
        }
    }

    private void clearFields() {
        initialField.setText("");
        fromField.setText("");
        toField.setText("");
        displayRecords(patients);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PatientReportSystem gui = new PatientReportSystem();
            gui.setVisible(true);
        });
    }
}

  


    
    
  

