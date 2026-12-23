// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import java.io.IOException;

public class t extends j {

    public t(IOException p0) {
        String var1 = t.a(p0);
        new j(var1, p0);
        return;
    }

    private static String a(IOException p0) {
        String var1 = p0.getMessage();
        if ((p0 instanceof SSLHandshakeException) == null || (p0 instanceof SSLHandshakeException) == 0) {
            // jump to target [offset 35]
        }
        Throwable var5 = p0.getCause();
        if ((var5 instanceof CertPathValidatorException) == null || (var5 instanceof CertPathValidatorException) == 0) {
            // jump to target [offset 27]
        }
        StringBuilder var9 = g.k(var1, "[CERT PATH: ");
        CertPath var10 = var5.getCertPath();
        StringBuilder var11 = var9.append(var10);
        StringBuilder var12 = var9.append("]");
        String var13 = var9.toString();
        return var13;
        return var9;
    }

    public IOException b() {
        Throwable var1 = super.getCause();
        return var1;
    }

    public Throwable getCause() {
        IOException var1 = this.b();
        return var1;
    }
}
