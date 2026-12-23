// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        String var3 = p0.getString("access_token");
        String var4 = p0.getString("expires_in");
        boolean var5 = m0.B0(var3, var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 29]
        }
        int var9 = this.b.c.q();
        this.b.c.r(var9, var3, "");
        if (this.a == null || this.a == 0) {
            // jump to target [offset 32]
        }
        this.a.a(i.Y0, var9);
        return;
        Logger var16 = m0.o0();
        var16.severe("OAUTH : FAILED TO RECEIVE ACCESS TOKEN");
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        this.a.c(i.Y0, "", 0, "", 0);
        return;
    }

    public void b(c p0) {
        Logger var1 = m0.o0();
        StringBuilder var2 = new StringBuilder("OAUTH ERROR :");
        String var3 = p0.getMessage();
        StringBuilder var4 = var2.append(var3);
        String var5 = var2.toString();
        var1.severe(var5);
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        this.a.c(i.Y0, "", 0, "", 0);
        return;
    }

    public void onCancel() {
        return;
    }
}
