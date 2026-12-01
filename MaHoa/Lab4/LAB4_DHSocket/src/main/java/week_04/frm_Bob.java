package week_04;

import javax.swing.JOptionPane;
import java.security.PublicKey;

/**
 * @author sinh vien
 */
public class frm_Bob extends javax.swing.JFrame {

    private java.security.KeyPair myKeys;      // cặp khóa DH của Bob (khóa riêng chỉ nằm trong bộ nhớ)
    private java.security.PublicKey peerKey;   // khóa công khai của Alice
    private byte[] secret;       // bí mật chung

    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btn_generate = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        sp_txt_mykey = new javax.swing.JScrollPane();
        txt_mykey = new javax.swing.JTextArea();
        btn_display = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        sp_txt_peerkey = new javax.swing.JScrollPane();
        txt_peerkey = new javax.swing.JTextArea();
        btn_secret = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        sp_txt_secret = new javax.swing.JScrollPane();
        txt_secret = new javax.swing.JTextArea();
        jLabel7 = new javax.swing.JLabel();
        txt_fingerprint = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        btn_encryptkey = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txt_deskey = new javax.swing.JTextField();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Bob - Diffie-Hellman");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN");
        btn_generate.setText("Bob's Key Generate");
        btn_generate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_generateActionPerformed(evt);
            }
        });
        jLabel2.setText("→ lưu data_lab4\\B.pub");
        jLabel3.setText("Bob public key:");
        txt_mykey.setColumns(20);
        txt_mykey.setEditable(false);
        txt_mykey.setLineWrap(true);
        txt_mykey.setRows(3);
        sp_txt_mykey.setViewportView(txt_mykey);
        btn_display.setText("Alice's Key Display");
        btn_display.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_displayActionPerformed(evt);
            }
        });
        jLabel4.setText("← đọc data_lab4\\A.pub");
        jLabel5.setText("Alice public key:");
        txt_peerkey.setColumns(20);
        txt_peerkey.setEditable(false);
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setRows(3);
        sp_txt_peerkey.setViewportView(txt_peerkey);
        btn_secret.setText("Make Secret Key");
        btn_secret.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_secretActionPerformed(evt);
            }
        });
        jLabel6.setText("Shared secret:");
        txt_secret.setColumns(20);
        txt_secret.setEditable(false);
        txt_secret.setLineWrap(true);
        txt_secret.setRows(3);
        sp_txt_secret.setViewportView(txt_secret);
        jLabel7.setText("Vân tay SHA-256:");
        txt_fingerprint.setEditable(false);
        jLabel8.setText("(so sánh với form bên kia: phải giống nhau)");
        btn_encryptkey.setText("Encrypt Secret Key");
        btn_encryptkey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_encryptkeyActionPerformed(evt);
            }
        });
        jLabel9.setText("→ tạo khóa DES, lưu data_lab4\\B.txt");
        jLabel10.setText("Khóa DES (HEX):");
        txt_deskey.setEditable(false);
        lbl_status.setText("Sẵn sàng.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_generate, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sp_txt_mykey, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_display, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sp_txt_peerkey, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_secret, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sp_txt_secret, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(12, 12, 12)
                .addComponent(txt_fingerprint, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_encryptkey, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addGap(12, 12, 12)
                .addComponent(txt_deskey, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_generate)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sp_txt_mykey, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_display)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sp_txt_peerkey, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_secret)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sp_txt_secret, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txt_fingerprint, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_encryptkey)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txt_deskey, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_status)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generateActionPerformed
        try {
            PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey);       // Bob dùng CÙNG p, g của Alice
            LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                    + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_generateActionPerformed

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_displayActionPerformed
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Alice. " + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_displayActionPerformed

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_secretActionPerformed
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. " + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_secretActionPerformed

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptkeyActionPerformed
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("B.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                    + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_encryptkeyActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(frm_Bob.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frm_Bob().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_display;
    private javax.swing.JButton btn_encryptkey;
    private javax.swing.JButton btn_generate;
    private javax.swing.JButton btn_secret;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JScrollPane sp_txt_mykey;
    private javax.swing.JScrollPane sp_txt_peerkey;
    private javax.swing.JScrollPane sp_txt_secret;
    private javax.swing.JTextArea txt_mykey;
    private javax.swing.JTextArea txt_peerkey;
    private javax.swing.JTextArea txt_secret;
    private javax.swing.JTextField txt_deskey;
    private javax.swing.JTextField txt_fingerprint;
    // End of variables declaration//GEN-END:variables
}
