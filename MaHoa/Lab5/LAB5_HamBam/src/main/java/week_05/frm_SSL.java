package week_05;

import javax.swing.JOptionPane;

/** @author sinh vien */
public class frm_SSL extends javax.swing.JFrame {

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        t_title = new javax.swing.JLabel();
        jl_txt_cn = new javax.swing.JLabel();
        txt_cn = new javax.swing.JTextField();
        jl_txt_days = new javax.swing.JLabel();
        txt_days = new javax.swing.JTextField();
        btn_gen = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        lbl_outlbl = new javax.swing.JLabel();
        scroll_txt_out = new javax.swing.JScrollPane();
        txt_out = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Tạo chứng chỉ X.509");
        t_title.setFont(new java.awt.Font("Segoe UI", 1, 18));
        t_title.setText("TẠO CHỨNG CHỈ X.509 (SHA256withRSA)");
        jl_txt_cn.setText("CN (tên chủ thể):");
        txt_cn.setText("lab5.local");
        jl_txt_days.setText("Hiệu lực (ngày):");
        txt_days.setText("365");
        btn_gen.setText("Tạo chứng chỉ");
        btn_gen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_genActionPerformed(evt);
            }
        });
        btn_save.setText("Lưu PEM");
        btn_save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_saveActionPerformed(evt);
            }
        });
        lbl_outlbl.setText("Thông tin chứng chỉ:");
        txt_out.setColumns(60);
        txt_out.setRows(16);
        txt_out.setLineWrap(true);
        txt_out.setWrapStyleWord(true);
        txt_out.setEditable(false);
        scroll_txt_out.setViewportView(txt_out);
        lbl_status.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(t_title)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_txt_cn)
                .addGap(8, 8, 8)
                .addComponent(txt_cn, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_txt_days)
                .addGap(8, 8, 8)
                .addComponent(txt_days, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_gen, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_outlbl)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll_txt_out, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_status)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(t_title)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_txt_cn)
                    .addComponent(txt_cn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_txt_days)
                    .addComponent(txt_days, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_gen)
                    .addComponent(btn_save)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_outlbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scroll_txt_out, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_status)
                .addContainerGap())
        );
        pack();
    }

    private void btn_genActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String cn = txt_cn.getText().trim();
            int days = Integer.parseInt(txt_days.getText().trim());
            SSLUtil.Result r = SSLUtil.generateSelfSigned(cn, days);
            java.security.cert.X509Certificate cert = r.certificate;
            String serialHex = cert.getSerialNumber().toString(16);
            String fp = SSLUtil.fingerprintSha256(cert);
            String info = String.format("Subject : %s%nIssuer  : %s%nSerial  : %s%nValid   : %s  ->  %s%nSigAlg  : %s%n%nSHA-256 fingerprint:%n%s%n%n%s",
                    cert.getSubjectX500Principal(), cert.getIssuerX500Principal(), serialHex,
                    cert.getNotBefore(), cert.getNotAfter(), cert.getSigAlgName(), fp, SSLUtil.toPem(cert));
            txt_out.setText(info);
            lbl_status.setText(HistoryDao.tryInsertCertificate(cert.getSubjectX500Principal().getName(), serialHex, fp));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi tạo chứng chỉ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (txt_out.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Chưa có chứng chỉ để lưu."); return; }
        FileTextIO.saveString(this, txt_out.getText(), "certificate.txt");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) { javax.swing.UIManager.setLookAndFeel(info.getClassName()); break; }
            }
        } catch (Exception ex) { }
        java.awt.EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }

    private javax.swing.JButton btn_gen;
    private javax.swing.JButton btn_save;
    private javax.swing.JLabel jl_txt_cn;
    private javax.swing.JLabel jl_txt_days;
    private javax.swing.JLabel lbl_outlbl;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JScrollPane scroll_txt_out;
    private javax.swing.JLabel t_title;
    private javax.swing.JTextField txt_cn;
    private javax.swing.JTextField txt_days;
    private javax.swing.JTextArea txt_out;
}
