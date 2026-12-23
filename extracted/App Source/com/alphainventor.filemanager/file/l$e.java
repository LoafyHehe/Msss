// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.r;
import ax.ts.e;

class l$e extends r {

    final l b;

    public l$e(l p0) {
        this.b = p0;
        super();
        return;
    }

    public void c(Object p0) {
        this.g(p0);
        return;
    }

    public Object d() {
        e var1 = this.h();
        return var1;
    }

    public e f() {
        Object var1 = super.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        boolean var5 = var1.w();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 6]
        }
        e var9 = this.h();
        return var9;
    }

    public void g(e p0) {
        l.o0(p0);
        return;
    }

    public e h() {
        Context var1 = this.b.p();
        int var2 = this.b.t();
        l$d var3 = new l$d(var1, 0, var2, 0);
        o var4 = var3.h(new Object[0]);
        Object var5 = var4.l();
        boolean var6 = var5.booleanValue();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        e var10 = var3.z();
        return var10;
        boolean var12 = var3.B();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 39]
        }
        b var16 = c.h();
        b var17 = var16.f();
        b var18 = var17.c("FTP CHANNEL OPEN ERROR 1");
        StringBuilder var19 = new StringBuilder("msg:");
        String var20 = var3.y();
        StringBuilder var21 = var19.append(var20);
        String var22 = var19.toString();
        b var23 = var18.g(var22);
        var23.h();
        k0 var25 = new k0(var10);
        throw var25;
        b var27 = c.h();
        b var28 = var27.f();
        b var29 = var28.d("FTP CHANNEL OPEN ERROR 2");
        b var30 = var29.l(var25);
        var30.h();
        var25.printStackTrace();
        k0 var33 = new k0(var10, var25);
        throw var33;
        throw var10;
    }

    public void i(e p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 12]
        }
        Logger var4 = l.p0();
        var4.severe("Try to release null ftpclient");
        return;
        boolean var7 = var4.w();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        super.e(var4);
        return;
    }
}
