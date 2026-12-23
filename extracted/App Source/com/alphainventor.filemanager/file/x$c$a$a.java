// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        String var3 = p0.getString("user");
        String var4 = p0.getString("password");
        boolean var5 = p0.getBoolean("invalid_cert");
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        boolean var9 = var3.contains("@");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        int var13 = this.c.d.q();
        this.c.d.r(var13, this.a, var4, var3, var3, var5);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        this.b.a(i.b1, var13);
        return;
    }

    public void b(c p0) {
        Logger var1 = x.Y0();
        StringBuilder var2 = new StringBuilder("NextCloud login error :");
        String var3 = p0.getMessage();
        StringBuilder var4 = var2.append(var3);
        String var5 = var2.toString();
        var1.severe(var5);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 16]
        }
        String var10 = p0.getMessage();
        this.b.c(i.b1, "", 0, "", var10);
        return;
    }

    public void onCancel() {
        return;
    }
}
