// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.f0$j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.k;
import ax.u6.o;

class f0$j$a implements c$a {

    final int X;
    final o Y;
    final f0$j Z;
    final k q;

    public f0$j$a(f0$j p0, k p1, int p2, o p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public void H() {
        this.q.b(i.Q0);
        return;
    }

    public void W(boolean p0, Object p1) {
        if (p0) {
            this.Z.t(this.X, this.Y);
            k var1 = z.d(i.Q0, this.X);
            i var2 = var1.u();
            i$d var3 = new i$d(var2);
            o var4 = var3.i(new Long[0]);
            b var5 = b.k();
            o0 var6 = var1.T();
            String var7 = var1.V();
            var5.s(var6, var7);
            this.q.a(i.Q0, this.X);
            return;
        }
        if ((p1 instanceof f0$f)) {
            HashMap var8 = new HashMap();
            String var9 = p1.e();
            Object var10 = var8.put("host_key", var9);
            String var11 = p1.g();
            Object var12 = var8.put("key_type", var11);
            String var13 = p1.f();
            Object var14 = var8.put("key_fingerprint", var13);
            this.q.d(i.Q0, this.X, var8);
            return;
        }
        if ((p1 instanceof String)) {
        } else {
            continue;
        }
        String var15 = this.Y.d();
        int var16 = this.Y.h();
        String var17 = this.Y.k();
        this.q.c(i.Q0, var15, var16, var17, p1);
        return;
    }
}
