// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.v6.p;

class MainActivity$y implements p$c {

    final MainActivity X;
    final String q;

    public MainActivity$y(MainActivity p0, String p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void O(p p0) {
        a var1 = a.i();
        a$d var2 = var1.o("ads_rewarded_dialog");
        a$d var3 = var2.b("unit", "desktop_reward");
        a$d var4 = var3.b("from", this.q);
        a$d var5 = var4.b("result", "cancel");
        var5.c();
        return;
    }

    public void S(p p0) {
        e var1 = this.X.u();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        e var6 = this.X.u();
        var6.U2();
        a var8 = a.i();
        a$d var9 = var8.o("ads_rewarded_dialog");
        a$d var10 = var9.b("unit", "desktop_reward");
        a$d var11 = var10.b("from", this.q);
        a$d var12 = var11.b("result", "confirm");
        var12.c();
        return;
    }

    public void x(p p0) {
        return;
    }
}
