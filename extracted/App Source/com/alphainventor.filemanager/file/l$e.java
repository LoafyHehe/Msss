// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 != null) {
            boolean var2 = var1.w();
            if (!var2) {
                e var3 = this.h();
            }
        }
        return var3;
    }

    public void g(e p0) {
        l.o0(p0);
        return;
    }

    public e h() {
        Context var1 = this.b.p();
        int var2 = this.b.t();
        l$d var3 = new l$d(var1, null, var2, null);
        o var4 = var3.h(new Object[0]);
        Object var5 = var4.l();
        boolean var6 = var5.booleanValue();
        if (var6) {
            e var7 = var3.z();
            return var7;
        } else {
            boolean var10 = var3.B();
            if (!var10) {
                b var11 = c.h();
                b var12 = var11.f();
                b var13 = var12.c("FTP CHANNEL OPEN ERROR 1");
                StringBuilder var14 = new StringBuilder("msg:");
                String var15 = var3.y();
                var14.append(var15);
                String var16 = var14.toString();
                b var17 = var13.g(var16);
                var17.h();
            }
            k0 var18 = new k0("Could not create transfer connection");
            throw var18;
            b var19 = c.h();
            b var20 = var19.f();
            b var21 = var20.d("FTP CHANNEL OPEN ERROR 2");
            b var22 = var21.l(var8);
            var22.h();
            var8.printStackTrace();
            k0 var23 = new k0(var7, var8);
            throw var23;
        }
        throw var9;
    }

    public void i(e p0) {
        if (p0 == null) {
            Logger var1 = l.p0();
            var1.severe("Try to release null ftpclient");
            return;
        }
        boolean var2 = p0.w();
        if (var2) {
            super.e(p0);
        }
        return;
    }
}
