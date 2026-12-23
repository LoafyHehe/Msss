// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.u6.o;
import java.security.cert.X509Certificate;

public class l0$a {

    public boolean a;
    public X509Certificate b;

    public l0$a() {
        super();
        return;
    }

    public void a(Context p0, o p1) {
        l0.O0(p0);
        StringBuilder var1 = new StringBuilder();
        String var2 = l0.q0(p1);
        var1.append(var2);
        var1.append("/");
        String var3 = var1.toString();
        URL var4 = new URL(var3);
        URLConnection var5 = var4.openConnection();
        var5.connect();
        this.a = true;
        Certificate[] var6 = var5.getServerCertificates();
        if (0 < var6.length) {
            if ((var6[0] instanceof X509Certificate)) {
                this.b = var6[0];
            } else {
                continue;
            }
        }
        var5.disconnect();
        return;
        this.a = false;
        this.a = false;
        l0$a$a var7 = new l0$a$a(this);
        new TrustManager[1][0] = var7;
        if (Build$VERSION.SDK_INT <= 28) {
            SSLContext var8 = SSLContext.getInstance("TLSv1.2");
        } else {
            SSLContext var9 = SSLContext.getInstance("TLSv1.3");
        }
        SecureRandom var10 = new SecureRandom();
        var9.init(null, new TrustManager[1], var10);
        URL var11 = new URL(var3);
        URLConnection var12 = var11.openConnection();
        SSLSocketFactory var13 = var9.getSocketFactory();
        var12.setSSLSocketFactory(var13);
        var12.connect();
        var12.disconnect();
        return;
    }
}
