package week_05;

import javax.swing.JOptionPane;

/** @author sinh vien */
public class frm_MD5 extends javax.swing.JFrame {

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        t_title = new javax.swing.JLabel();
        lbl_in = new javax.swing.JLabel();
        scroll_txt_input = new javax.swing.JScrollPane();
        txt_input = new javax.swing.JTextArea();
        jl_txt_md5 = new javax.swing.JLabel();
        txt_md5 = new javax.swing.JTextField();
        btn_open = new javax.swing.JButton();
        btn_hash = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Băm MD5");
        t_title.setFont(new java.awt.Font("Segoe UI", 1, 18));
        t_title.setText("BĂM MD5");
        lbl_in.setText("Văn bản cần băm (hoặc mở tệp .txt):");
        txt_input.setColumns(50);
        txt_input.setRows(6);
        txt_input.setLineWrap(true);
        txt_input.setWrapStyleWord(true);
        scroll_txt_input.setViewportView(txt_input);
        jl_txt_md5.setText("MD5 (hex):");
        txt_md5.setEditable(false);
        btn_open.setText("Mở tệp .txt");
        btn_open.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_openActionPerformed(evt);
            }
        });
        btn_hash.setText("Băm MD5");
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
                .addComponent(jl_txt_md5)
                .addGap(8, 8, 8)
                .addComponent(txt_md5, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_open, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btn_hash, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(lbl_in)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scroll_txt_input, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_txt_md5)
                    .addComponent(txt_md5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_open)
                    .addComponent(btn_hash)
                    .addComponent(btn_save)
                )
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
            String text = txt_input.getText();
            if (text.isEmpty()) { JOptionPane.showMessageDialog(this, "Chưa có văn bản."); return; }
            String out = MD5Util.md5(text);
            txt_md5.setText(out);
            String label = text.length() > 40 ? text.substring(0, 40) + "..." : text;
            lbl_status.setText(HistoryDao.tryInsertDigest("MD5", label, out));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (txt_md5.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Chưa có kết quả để lưu."); return; }
        FileTextIO.saveString(this, txt_md5.getText(), "md5.txt");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) { javax.swing.UIManager.setLookAndFeel(info.getClassName()); break; }
            }
        } catch (Exception ex) { }
        java.awt.EventQueue.invokeLater(() -> new frm_MD5().setVisible(true));
    }

    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_open;
    private javax.swing.JButton btn_save;
    private javax.swing.JLabel jl_txt_md5;
    private javax.swing.JLabel lbl_in;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JScrollPane scroll_txt_input;
    private javax.swing.JLabel t_title;
    private javax.swing.JTextArea txt_input;
    private javax.swing.JTextField txt_md5;
}
