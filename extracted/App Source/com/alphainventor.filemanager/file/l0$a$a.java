// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l0$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

class l0$a$a implements X509TrustManager {

    final l0$a a;

    public l0$a$a(l0$a p0) {
        this.a = p0;
        super();
        return;
    }

    public void checkClientTrusted(X509Certificate[] p0, String p1) {
        return;
    }

    public void checkServerTrusted(X509Certificate[] p0, String p1) {
        this.a.b = p0[0];
        p0[0].checkValidity();
        return;
        CertificateException var1 = new CertificateException("Certificate not valid or trusted.");
        throw var1;
    }

    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
