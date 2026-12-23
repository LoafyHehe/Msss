// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.x$c$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.os.Bundle;
import ax.c7.k;
import ax.f7.c;

class x$c$a$a implements b$d {

    final String a;
    final k b;
    final x$c$a c;

    public x$c$a$a(x$c$a p0, String p1, k p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public void a(Bundle p0) {
        CookieSyncManager var1 = CookieSyncManager.getInstance();
        var1.sync();
        String var2 = p0.getString("user");
        String var3 = p0.getString("password");
        boolean var4 = p0.getBoolean("invalid_cert");
        if (var2 != null) {
            boolean var5 = var2.contains("@");
            if (var5) {
            } else {
            }
        }
        int var6 = this.c.d.q();
        this.c.d.r(var6, this.a, var3, var2, var2, var4);
        if (this.b != null) {
            this.b.a(i.b1, var6);
        }
        return;
    }

    public void b(c p0) {
        Logger var1 = x.Y0();
        StringBuilder var2 = new StringBuilder("NextCloud login error :");
        String var3 = p0.getMessage();
        var2.append(var3);
        String var4 = var2.toString();
        var1.severe(var4);
        if (this.b != null) {
            String var5 = p0.getMessage();
            this.b.c(i.b1, "", 0, "", var5);
        }
        return;
    }

    public void onCancel() {
        return;
    }
}
