package week_05;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Date;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

/** Tạo chứng chỉ X.509 tự ký, ký bằng SHA256withRSA (khóa RSA 2048 bit). */
public final class SSLUtil {

    private SSLUtil() {
    }

    /** Kết quả: chứng chỉ vừa tạo kèm cặp khóa RSA. */
    public static final class Result {
        public final X509Certificate certificate;
        public final KeyPair keyPair;
        Result(X509Certificate c, KeyPair k) {
            this.certificate = c;
            this.keyPair = k;
        }
    }

    public static Result generateSelfSigned(String commonName, int validDays) throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048, new SecureRandom());
        KeyPair kp = kpg.generateKeyPair();

        long now = System.currentTimeMillis();
        Date notBefore = new Date(now);
        Date notAfter = new Date(now + validDays * 24L * 60L * 60L * 1000L);
        BigInteger serial = BigInteger.valueOf(now);
        X500Name subject = new X500Name("CN=" + commonName);

        X509v3CertificateBuilder builder = new JcaX509v3CertificateBuilder(
                subject, serial, notBefore, notAfter, subject, kp.getPublic());
        ContentSigner signer = new JcaContentSignerBuilder("SHA256withRSA").build(kp.getPrivate());
        X509Certificate cert = new JcaX509CertificateConverter().getCertificate(builder.build(signer));
        return new Result(cert, kp);
    }

    /** Vân tay SHA-256 của chứng chỉ (dạng hex). */
    public static String fingerprintSha256(X509Certificate cert) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        return HashUtil.toHex(md.digest(cert.getEncoded()));
    }

    /** Xuất chứng chỉ ra định dạng PEM để lưu/đối chiếu. */
    public static String toPem(X509Certificate cert) throws Exception {
        String b64 = Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(cert.getEncoded());
        return "-----BEGIN CERTIFICATE-----\n" + b64 + "\n-----END CERTIFICATE-----";
    }
}
