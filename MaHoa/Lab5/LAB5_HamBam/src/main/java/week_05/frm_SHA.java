package week_05;

import javax.swing.JOptionPane;

/** @author sinh vien */
public class frm_SHA extends javax.swing.JFrame {

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        t_title = new javax.swing.JLabel();
        lbl_in = new javax.swing.JLabel();
        scroll_txt_input = new javax.swing.JScrollPane();
        txt_input = new javax.swing.JTextArea();
        jl_cbo_algo = new javax.swing.JLabel();
        cbo_algo = new javax.swing.JComboBox<>();
        btn_open = new javax.swing.JButton();
        btn_hash = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        lbl_outlbl = new javax.swing.JLabel();
        scroll_txt_out = new javax.swing.JScrollPane();
        txt_out = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Các hàm băm SHA");
        t_title.setFont(new java.awt.Font("Segoe UI", 1, 18));
        t_title.setText("CÁC HÀM BĂM SHA");
        lbl_in.setText("Văn bản cần băm:");
        txt_input.setColumns(50);
        txt_input.setRows(6);
        txt_input.setLineWrap(true);
        txt_input.setWrapStyleWord(true);
        scroll_txt_input.setViewportView(txt_input);
        jl_cbo_algo.setText("Thuật toán:");
        cbo_algo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SHA-1", "SHA-256", "SHA-512" }));
        btn_open.setText("Mở tệp .txt");
        btn_open.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_openActionPerformed(evt);
            }
        });
        btn_hash.setText("Băm");
        btn_hash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hashActionPerformed(evt);
            }
        });
        btn_save.setText("Lưu kết quả");
        btn_save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_saveActionPerformed(evt);
            }
        });
        lbl_outlbl.setText("Giá trị băm (hex):");
        txt_out.setColumns(50);
        txt_out.setRows(3);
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
                .addComponent(lbl_in)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll_txt_input, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_cbo_algo)
                .addGap(8, 8, 8)
                .addComponent(cbo_algo, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_open, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btn_hash, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_outlbl)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll_txt_out, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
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
                .addComponent(lbl_in)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scroll_txt_input, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_cbo_algo)
                    .addComponent(cbo_algo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_open)
                    .addComponent(btn_hash)
                    .addComponent(btn_save)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_outlbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scroll_txt_out, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_status)
                .addContainerGap())
        );
        pack();
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        FileTextIO.openText(this, txt_input);
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String v = (String) cbo_algo.getSelectedItem();
            String text = txt_input.getText();
            String out = SHAUtil.sha(v, text);
            txt_out.setText(out);
            String label = text.length() > 40 ? text.substring(0, 40) + "..." : text;
            lbl_status.setText(HistoryDao.tryInsertDigest(v, label, out));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (txt_out.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Chưa có kết quả để lưu."); return; }
        FileTextIO.saveString(this, txt_out.getText(), "sha.txt");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) { javax.swing.UIManager.setLookAndFeel(info.getClassName()); break; }
            }
        } catch (Exception ex) { }
        java.awt.EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }

    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_open;
    private javax.swing.JButton btn_save;
    private javax.swing.JComboBox<String> cbo_algo;
    private javax.swing.JLabel jl_cbo_algo;
    private javax.swing.JLabel lbl_in;
    private javax.swing.JLabel lbl_outlbl;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JScrollPane scroll_txt_input;
    private javax.swing.JScrollPane scroll_txt_out;
    private javax.swing.JLabel t_title;
    private javax.swing.JTextArea txt_input;
    private javax.swing.JTextArea txt_out;
}
