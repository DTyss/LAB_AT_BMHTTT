package week_05;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/** Ghi/đọc 3 bảng của LAB5_HamBam. KHÔNG lưu mật khẩu thô; chỉ lưu vân tay băm/BCrypt. */
public final class HistoryDao {

    private HistoryDao() {
    }

    // ---- HashHistory ----
    public static String tryInsertDigest(String algorithm, String inputLabel, String digestHex) {
        if (!DbConfig.isReady()) {
            return "(Chưa kết nối SQL Server - chưa lưu lịch sử)";
        }
        String sql = "INSERT INTO dbo.HashHistory(algorithm, input_label, digest_hex) VALUES (?, ?, ?)";
        try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, algorithm);
            ps.setString(2, inputLabel.length() > 200 ? inputLabel.substring(0, 200) : inputLabel);
            ps.setString(3, digestHex);
            ps.executeUpdate();
            return "(Đã lưu lịch sử SQL Server)";
        } catch (SQLException ex) {
            return "(Lỗi lưu lịch sử: " + ex.getMessage() + ")";
        }
    }

    // ---- CertificateHistory ----
    public static String tryInsertCertificate(String subject, String serialHex, String sha256Fingerprint) {
        if (!DbConfig.isReady()) {
            return "(Chưa kết nối SQL Server - chưa lưu chứng chỉ)";
        }
        String sql = "INSERT INTO dbo.CertificateHistory(subject, serial_hex, sha256_fingerprint) VALUES (?, ?, ?)";
        try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, subject);
            ps.setString(2, serialHex);
            ps.setString(3, sha256Fingerprint);
            ps.executeUpdate();
            return "(Đã lưu chứng chỉ vào SQL Server)";
        } catch (SQLException ex) {
            return "(Lỗi lưu chứng chỉ: " + ex.getMessage() + ")";
        }
    }

    // ---- PasswordUsers ----
    public static String registerUser(String username, String bcryptHash) throws SQLException {
        String del = "DELETE FROM dbo.PasswordUsers WHERE username = ?";
        String ins = "INSERT INTO dbo.PasswordUsers(username, bcrypt_hash) VALUES (?, ?)";
        try (Connection con = DbConfig.open()) {
            try (PreparedStatement ps = con.prepareStatement(del)) {
                ps.setString(1, username);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement(ins)) {
                ps.setString(1, username);
                ps.setString(2, bcryptHash);
                ps.executeUpdate();
            }
        }
        return "Đã lưu tài khoản '" + username + "' với mật khẩu băm BCrypt.";
    }

    public static String loadBcryptHash(String username) throws SQLException {
        String sql = "SELECT bcrypt_hash FROM dbo.PasswordUsers WHERE username = ?";
        try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString(1) : null;
            }
        }
    }

    // ---- frm_LichSu ----
    public static DefaultTableModel emptyModel() {
        return new DefaultTableModel(new Object[] {"ID", "Thời gian", "Thuật toán", "Nhãn dữ liệu", "Giá trị băm"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static DefaultTableModel loadLatest(int top) throws SQLException {
        DefaultTableModel model = emptyModel();
        String sql = "SELECT TOP (?) id, created_at, algorithm, input_label, digest_hex "
                + "FROM dbo.HashHistory ORDER BY id DESC";
        try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, top);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[] {rs.getLong(1), rs.getTimestamp(2),
                            rs.getString(3), rs.getString(4), rs.getString(5)});
                }
            }
        }
        return model;
    }
}
