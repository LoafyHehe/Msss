// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        StringBuilder var2 = new StringBuilder();
        String var3 = l0.q0(p1);
        StringBuilder var4 = var2.append(var3);
        StringBuilder var5 = var2.append("/");
        String var6 = var2.toString();
        URL var7 = new URL(var6);
        URLConnection var8 = var7.openConnection();
        var8.connect();
        this.a = 1;
        Certificate[] var11 = var8.getServerCertificates();
        if (0 >= r3) {
            // jump to target [offset 16]
        }
        if ((var11[0] instanceof X509Certificate) == null || (var11[0] instanceof X509Certificate) == 0) {
            // jump to target [offset 7]
        }
        this.b = var11[0];
        var8.disconnect();
        return;
        this.a = 0;
        this.a = 0;
        l0$a$a var23 = new l0$a$a(this);
        new TrustManager[1][0] = var23;
        if (Build$VERSION.SDK_INT > 28) {
            // jump to target [offset 9]
        }
        SSLContext var28 = SSLContext.getInstance("TLSv1.2");
        SSLContext var29 = SSLContext.getInstance("TLSv1.3");
        SecureRandom var30 = new SecureRandom();
        var29.init(0, new TrustManager[1], var30);
        URL var32 = new URL(var6);
        URLConnection var33 = var32.openConnection();
        SSLSocketFactory var34 = var29.getSocketFactory();
        var33.setSSLSocketFactory(var34);
        var33.connect();
        var33.disconnect();
        return;
    }
}
