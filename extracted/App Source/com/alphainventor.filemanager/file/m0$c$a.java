// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        String var2 = p0.getString("access_token");
        String var3 = p0.getString("expires_in");
        boolean var4 = m0.B0(var2, var3);
        if (var4) {
            Context var5 = this.e.f.p();
            m0$e var6 = m0.A0(var5);
            var6.r(this.a, var2, "");
            Context var7 = this.e.f.p();
            int var8 = this.e.f.t();
            m0$d var9 = new m0$d(var7, this.b, this.c, this.e.f, var8, this.d);
            o var10 = m0.q0(this.e.f, var9);
            o var11 = m0.p0(this.e.f);
            o var12 = var11.i(new Object[0]);
            return;
        }
        Logger var13 = m0.o0();
        var13.severe("OAUTH : FAILED TO RECEIVE ACCESS TOKEN 2");
        this.d.W(false, null);
        return;
    }

    public void b(c p0) {
        Logger var1 = m0.o0();
        StringBuilder var2 = new StringBuilder("OAUTH ERROR 2:");
        String var3 = p0.getMessage();
        var2.append(var3);
        String var4 = var2.toString();
        var1.severe(var4);
        this.d.W(false, null);
        return;
    }

    public void onCancel() {
        this.d.W(false, null);
        return;
    }
}
