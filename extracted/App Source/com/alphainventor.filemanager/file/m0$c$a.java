// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m0$c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import ax.f7.c;

class m0$c$a implements b$d {

    final int a;
    final Activity b;
    final Fragment c;
    final c$a d;
    final m0$c e;

    public m0$c$a(m0$c p0, int p1, Activity p2, Fragment p3, c$a p4) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p0;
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
            // jump to target [offset 69]
        }
        Context var9 = this.e.f.p();
        m0$e var10 = m0.A0(var9);
        var10.r(this.a, var3, "");
        Context var12 = this.e.f.p();
        int var13 = this.e.f.t();
        m0$d var14 = new m0$d(var12, this.b, this.c, this.e.f, var13, this.d);
        o var15 = m0.q0(this.e.f, var14);
        o var16 = m0.p0(this.e.f);
        o var17 = var16.i(new Object[0]);
        return;
        Logger var19 = m0.o0();
        var19.severe("OAUTH : FAILED TO RECEIVE ACCESS TOKEN 2");
        this.d.W(0, 0);
        return;
    }

    public void b(c p0) {
        Logger var1 = m0.o0();
        StringBuilder var2 = new StringBuilder("OAUTH ERROR 2:");
        String var3 = p0.getMessage();
        StringBuilder var4 = var2.append(var3);
        String var5 = var2.toString();
        var1.severe(var5);
        this.d.W(0, 0);
        return;
    }

    public void onCancel() {
        this.d.W(0, 0);
        return;
    }
}
