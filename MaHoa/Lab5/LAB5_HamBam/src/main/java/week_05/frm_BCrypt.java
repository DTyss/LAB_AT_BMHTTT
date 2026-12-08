package week_05;

import javax.swing.JOptionPane;

/** @author sinh vien */
public class frm_BCrypt extends javax.swing.JFrame {

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        t_title = new javax.swing.JLabel();
        jl_txt_user2 = new javax.swing.JLabel();
        txt_user2 = new javax.swing.JTextField();
        jl_txt_pw = new javax.swing.JLabel();
        txt_pw = new javax.swing.JPasswordField();
        btn_hash = new javax.swing.JButton();
        btn_verify = new javax.swing.JButton();
        lbl_outlbl = new javax.swing.JLabel();
        scroll_txt_out = new javax.swing.JScrollPane();
        txt_out = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Băm mật khẩu bằng BCrypt");
        t_title.setFont(new java.awt.Font("Segoe UI", 1, 18));
        t_title.setText("BĂM MẬT KHẨU BẰNG BCRYPT");
        jl_txt_user2.setText("Tên đăng nhập:");
        txt_user2.setText("user01");
        jl_txt_pw.setText("Mật khẩu:");
        btn_hash.setText("Băm & lưu");
        btn_hash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hashActionPerformed(evt);
            }
        });
        btn_verify.setText("Kiểm tra");
        btn_verify.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_verifyActionPerformed(evt);
            }
        });
        lbl_outlbl.setText("Chuỗi BCrypt:");
        txt_out.setColumns(60);
        txt_out.setRows(5);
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
                .addComponent(jl_txt_user2)
                .addGap(8, 8, 8)
                .addComponent(txt_user2, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jl_txt_pw)
                .addGap(8, 8, 8)
                .addComponent(txt_pw, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_hash, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btn_verify, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(jl_txt_user2)
                    .addComponent(txt_user2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jl_txt_pw)
                    .addComponent(txt_pw, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_hash)
                    .addComponent(btn_verify)
                )
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_outlbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scroll_txt_out, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_status)
                .addContainerGap())
        );
        pack();
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        char[] pw = txt_pw.getPassword();
        if (pw.length == 0) { JOptionPane.showMessageDialog(this, "Chưa nhập mật khẩu."); return; }
        String h = BCryptUtil.hash(pw);
        txt_out.setText(h);
        String user = txt_user2.getText().trim();
        if (DbConfig.isReady() && !user.isEmpty()) {
            try { lbl_status.setText(HistoryDao.registerUser(user, h)); }
            catch (Exception ex) { lbl_status.setText("Lỗi lưu SQL: " + ex.getMessage()); }
        } else {
            lbl_status.setText("Đã băm (chưa lưu SQL - cần kết nối DB và nhập tên đăng nhập).");
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        char[] pw = txt_pw.getPassword();
        String user = txt_user2.getText().trim();
        String stored = txt_out.getText().trim();
        try {
            if (DbConfig.isReady() && !user.isEmpty()) {
                String db = HistoryDao.loadBcryptHash(user);
                if (db != null) stored = db;
            }
        } catch (Exception ex) { }
        if (stored.isEmpty()) { lbl_status.setText("Chưa có chuỗi băm để kiểm tra."); return; }
        boolean ok = BCryptUtil.verify(pw, stored);
        lbl_status.setText(ok ? "ĐÚNG mật khẩu (khớp chuỗi băm)." : "SAI mật khẩu.");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) { javax.swing.UIManager.setLookAndFeel(info.getClassName()); break; }
            }
        } catch (Exception ex) { }
        java.awt.EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }

    private javax.swing.JButton btn_hash;
    private javax.swing.JButton btn_verify;
    private javax.swing.JLabel jl_txt_pw;
    private javax.swing.JLabel jl_txt_user2;
    private javax.swing.JLabel lbl_outlbl;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JScrollPane scroll_txt_out;
    private javax.swing.JLabel t_title;
    private javax.swing.JTextArea txt_out;
    private javax.swing.JPasswordField txt_pw;
    private javax.swing.JTextField txt_user2;
}
