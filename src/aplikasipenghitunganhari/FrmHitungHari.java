package aplikasipenghitunganhari;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class FrmHitungHari extends javax.swing.JFrame {

    public FrmHitungHari() {
        initComponents();
        setLocationRelativeTo(null); // agar JFrame tampil di tengah
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbBulan = new javax.swing.JComboBox<>();
        spnTahun = new javax.swing.JSpinner();
        btnHitung = new javax.swing.JButton();
        lblHasil = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jCalendarAwal = new com.toedter.calendar.JCalendar();
        jCalendarAkhir = new com.toedter.calendar.JCalendar();
        btnSelisih = new javax.swing.JButton();
        lblSelisih = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplikasi Penghitungan Hari");

        jPanel1.setBackground(new java.awt.Color(230, 245, 255));

        jLabel1.setText("Pilih Bulan:");
        jLabel2.setText("Masukkan Tahun:");

        cmbBulan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Januari", "Februari", "Maret", "April", "Mei", "Juni",
            "Juli", "Agustus", "September", "Oktober", "November", "Desember"
        }));

        spnTahun.setModel(new javax.swing.SpinnerNumberModel(2024, 1, 9999, 1));
        spnTahun.addChangeListener(evt -> spnTahunStateChanged(evt));

        btnHitung.setText("Hitung Hari");
        btnHitung.addActionListener(evt -> btnHitungActionPerformed(evt));

        lblHasil.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblHasil.setText("Jumlah hari: -");

        lblInfo.setText("Hari pertama dan terakhir akan muncul di sini");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel3.setText("Tanggal Awal");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel4.setText("Tanggal Akhir");

        btnSelisih.setText("Hitung Selisih Hari");
        btnSelisih.addActionListener(evt -> btnSelisihActionPerformed(evt));

        lblSelisih.setFont(new java.awt.Font("Segoe UI", 1, 14));
        lblSelisih.setText("Selisih hari: -");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHasil)
                    .addComponent(lblInfo)
                    .addComponent(lblSelisih)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbBulan, 0, 150, Short.MAX_VALUE)
                            .addComponent(spnTahun))
                        .addGap(18, 18, 18)
                        .addComponent(btnHitung))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(145, 145, 145)
                        .addComponent(jLabel4))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jCalendarAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jCalendarAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(150, 150, 150)
                        .addComponent(btnSelisih)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbBulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHitung))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(spnTahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblHasil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblInfo)
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCalendarAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCalendarAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSelisih)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSelisih)
                .addContainerGap(20, Short.MAX_VALUE))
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

    // === EVENT Tombol Hitung Hari ===
    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {
        int bulan = cmbBulan.getSelectedIndex() + 1;
        int tahun = (int) spnTahun.getValue();

        YearMonth ym = YearMonth.of(tahun, bulan);
        int jumlahHari = ym.lengthOfMonth();

        LocalDate pertama = ym.atDay(1);
        LocalDate terakhir = ym.atEndOfMonth();

        lblHasil.setText("Jumlah hari: " + jumlahHari);
        lblInfo.setText("Hari pertama: " + pertama.getDayOfWeek() +
                        " | Hari terakhir: " + terakhir.getDayOfWeek());
    }

    // === EVENT Spinner Tahun ===
    private void spnTahunStateChanged(javax.swing.event.ChangeEvent evt) {
        lblHasil.setText("Jumlah hari: -");
        lblInfo.setText("");
    }

    // === EVENT Tombol Selisih ===
    private void btnSelisihActionPerformed(java.awt.event.ActionEvent evt) {
        Date tgl1 = jCalendarAwal.getDate();
        Date tgl2 = jCalendarAkhir.getDate();

        LocalDate d1 = tgl1.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
        LocalDate d2 = tgl2.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();

        long selisih = ChronoUnit.DAYS.between(d1, d2);
        lblSelisih.setText("Selisih hari: " + Math.abs(selisih) + " hari");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrmHitungHari().setVisible(true));
    }

    // === Deklarasi Komponen ===
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnSelisih;
    private javax.swing.JComboBox<String> cmbBulan;
    private com.toedter.calendar.JCalendar jCalendarAkhir;
    private com.toedter.calendar.JCalendar jCalendarAwal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblSelisih;
    private javax.swing.JSpinner spnTahun;
}
