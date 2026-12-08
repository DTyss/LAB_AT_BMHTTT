package week_05;

import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import java.nio.file.Path;

/** @author sinh vien */
public class frm_FileHash extends javax.swing.JFrame {

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        t_title = new javax.swing.JLabel();
        jl_txt_file = new javax.swing.JLabel();
        txt_file = new javax.swing.JTextField();
        btn_pick = new javax.swing.JButton();
        jl_cbo_algo = new javax.swing.JLabel();
        cbo_algo = new javax.swing.JComboBox<>();
        btn_compute = new javax.swing.JButton();
        jl_txt_hash = new javax.swing.JLabel();
        txt_hash = new javax.swing.JTextField();
        jl_txt_expected = new javax.swing.JLabel();
        txt_expected = new javax.swing.JTextField();
        btn_verify = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kiểm tra toàn vẹn tệp");
        t_title.setFont(new java.awt.Font("Segoe UI", 1, 18));
        t_title.setText("KIỂM TRA TOÀN VẸN TỆP");
        jl_txt_file.setText("Tệp:");
        txt_file.setEditable(false);
        btn_pick.setText("Chọn tệp...");
        btn_pick.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_pickActionPerformed(evt);
            }
        });
        jl_cbo_algo.setText("Thuật toán:");
        cbo_algo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MD5", "SHA-256", "SHA-512" }));
        btn_compute.setText("Tính băm");
        btn_compute.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_computeActionPerformed(evt);
            }
        });
        jl_txt_hash.setText("Vân tay:");
        txt_hash.setEditable(false);
        jl_txt_expected.setText("Vân tay mong đợi:");
        btn_verify.setText("So sánh");
        btn_verify.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_verifyActionPerformed(evt);
            }
        });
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
                .addComponent(jl_txt_file)
                .addGap(8, 8, 8)
                .addComponent(txt_file, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_pick, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_cbo_algo)
                .addGap(8, 8, 8)
                .addComponent(cbo_algo, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_compute, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_txt_hash)
                .addGap(8, 8, 8)
                .addComponent(txt_hash, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_txt_expected)
                .addGap(8, 8, 8)
                .addComponent(txt_expected, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_verify, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                    .addComponent(jl_txt_file)
                    .addComponent(txt_file, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_pick)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_cbo_algo)
                    .addComponent(cbo_algo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_compute)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_txt_hash)
                    .addComponent(txt_hash, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_txt_expected)
                    .addComponent(txt_expected, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_verify)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_status)
                .addContainerGap())
        );
        pack();
    }

    private void btn_pickActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_file.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void btn_computeActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String p = txt_file.getText().trim();
            if (p.isEmpty()) { JOptionPane.showMessageDialog(this, "Chưa chọn tệp."); return; }
            String algo = (String) cbo_algo.getSelectedItem();
            String h = FileHashUtil.hashFile(algo, Path.of(p));
            txt_hash.setText(h);
            lbl_status.setText(HistoryDao.tryInsertDigest(algo, new java.io.File(p).getName(), h));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        boolean ok = FileHashUtil.matches(txt_expected.getText(), txt_hash.getText());
        lbl_status.setText(ok ? "KHỚP: tệp toàn vẹn." : "KHÁC: tệp đã bị thay đổi hoặc chưa tính băm.");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) { javax.swing.UIManager.setLookAndFeel(info.getClassName()); break; }
            }
        } catch (Exception ex) { }
        java.awt.EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }

    private javax.swing.JButton btn_compute;
    private javax.swing.JButton btn_pick;
    private javax.swing.JButton btn_verify;
    private javax.swing.JComboBox<String> cbo_algo;
    private javax.swing.JLabel jl_cbo_algo;
    private javax.swing.JLabel jl_txt_expected;
    private javax.swing.JLabel jl_txt_file;
    private javax.swing.JLabel jl_txt_hash;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JLabel t_title;
    private javax.swing.JTextField txt_expected;
    private javax.swing.JTextField txt_file;
    private javax.swing.JTextField txt_hash;
}
