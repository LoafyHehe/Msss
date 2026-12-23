// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.c7.k;
import ax.l6.i;
import java.util.Map;

class MainActivity$i implements k {

    final MainActivity a;

    public MainActivity$i(MainActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(i p0, int p1) {
        this.a.v2();
        Context var2 = this.a.getApplicationContext();
        j0 var3 = j0.e(var2, p0);
        s var4 = var3.i(p1);
        Bookmark var5 = Bookmark.o(var4);
        this.a.o2(var5, "cloud_add", 0, 0, 0);
        return;
    }

    public void b(i p0) {
        return;
    }

    public void c(i p0, String p1, int p2, String p3, String p4) {
        String var1 = p0.E(this.a);
        new Object[1][0] = var1;
        String var3 = this.a.getString(2131952340, new Object[1]);
        boolean var4 = TextUtils.isEmpty(p4);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 54]
        }
        e var8 = this.a.u();
        boolean var9 = j.o(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        String var13 = d.s(var3, " : ", p4);
        boolean var14 = p4.contains("ERR_SSL_VERSION_OR_CIPHER_MISMATCH");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 27]
        }
        StringBuilder var18 = new StringBuilder();
        StringBuilder var19 = var18.append(var13);
        StringBuilder var20 = var18.append(" (");
        StringBuilder var21 = var18.append(p4);
        StringBuilder var22 = var18.append(")");
        String var23 = var18.toString();
        Toast var24 = Toast.makeText(this.a, var23, 1);
        var24.show();
        return;
    }

    public void d(i p0, int p1, Map p2) {
        if (p0 != i.V0) {
            // jump to target [offset 27]
        }
        w var4 = new w();
        FragmentManager var5 = this.a.getSupportFragmentManager();
        var4.f3(var5, "dropbox_confirm");
        MainActivity$i$a var7 = new MainActivity$i$a(this, p1);
        var4.m3(var7);
        return;
        b.f();
        return;
    }
}
