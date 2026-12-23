// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        Context var1 = this.a.getApplicationContext();
        j0 var2 = j0.e(var1, p0);
        s var3 = var2.i(p1);
        Bookmark var4 = Bookmark.o(var3);
        this.a.o2(var4, "cloud_add", null, null, null);
        return;
    }

    public void b(i p0) {
        return;
    }

    public void c(i p0, String p1, int p2, String p3, String p4) {
        String var1 = p0.E(this.a);
        new Object[1][0] = var1;
        String var2 = this.a.getString(2131952340, new Object[1]);
        boolean var3 = TextUtils.isEmpty(p4);
        if (!var3) {
            e var4 = this.a.u();
            boolean var5 = j.o(var4);
            if (var5) {
                String var6 = d.s(var2, " : ", p4);
            } else {
                boolean var7 = p4.contains("ERR_SSL_VERSION_OR_CIPHER_MISMATCH");
                if (var7) {
                    StringBuilder var8 = new StringBuilder();
                    var8.append(var2);
                    var8.append(" (");
                    var8.append(p4);
                    var8.append(")");
                    String var9 = var8.toString();
                }
            }
        }
        Toast var10 = Toast.makeText(this.a, var9, 1);
        var10.show();
        return;
    }

    public void d(i p0, int p1, Map p2) {
        if (p0 == i.V0) {
            w var1 = new w();
            FragmentManager var2 = this.a.getSupportFragmentManager();
            var1.f3(var2, "dropbox_confirm");
            MainActivity$i$a var3 = new MainActivity$i$a(this, p1);
            var1.m3(var3);
            return;
        }
        b.f();
        return;
    }
}
