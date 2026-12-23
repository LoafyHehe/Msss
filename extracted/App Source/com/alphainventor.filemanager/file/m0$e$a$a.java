// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m0$e$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.os.Bundle;
import ax.c7.k;
import ax.f7.c;

class m0$e$a$a implements b$d {

    final k a;
    final m0$e$a b;

    public m0$e$a$a(m0$e$a p0, k p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void a(Bundle p0) {
        CookieSyncManager var1 = CookieSyncManager.getInstance();
        var1.sync();
        String var2 = p0.getString("access_token");
        String var3 = p0.getString("expires_in");
        boolean var4 = m0.B0(var2, var3);
        if (var4) {
            int var5 = this.b.c.q();
            this.b.c.r(var5, var2, "");
            if (this.a == null) { break; }
            this.a.a(i.Y0, var5);
            return;
        }
        Logger var6 = m0.o0();
        var6.severe("OAUTH : FAILED TO RECEIVE ACCESS TOKEN");
        if (this.a != null) {
            this.a.c(i.Y0, "", 0, "", null);
        }
        return;
    }

    public void b(c p0) {
        Logger var1 = m0.o0();
        StringBuilder var2 = new StringBuilder("OAUTH ERROR :");
        String var3 = p0.getMessage();
        var2.append(var3);
        String var4 = var2.toString();
        var1.severe(var4);
        if (this.a != null) {
            this.a.c(i.Y0, "", 0, "", null);
        }
        return;
    }

    public void onCancel() {
        return;
    }
}
