// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 57]
        }
        this.Z.t(this.X, this.Y);
        k var5 = z.d(i.Q0, this.X);
        i var6 = var5.u();
        i$d var7 = new i$d(var6);
        o var8 = var7.i(new Long[0]);
        b var9 = b.k();
        o0 var10 = var5.T();
        String var11 = var5.V();
        var9.s(var10, var11);
        this.q.a(i.Q0, this.X);
        return;
        if ((this.q instanceof f0$f) == null || (this.q instanceof f0$f) == 0) {
            // jump to target [offset 46]
        }
        HashMap var18 = new HashMap();
        String var19 = this.q.e();
        Object var20 = var18.put("host_key", var19);
        String var21 = this.q.g();
        Object var22 = var18.put("key_type", var21);
        String var23 = this.q.f();
        Object var24 = var18.put("key_fingerprint", var23);
        this.q.d(i.Q0, this.X, var18);
        return;
        if ((this.q instanceof String) == null || (this.q instanceof String) == 0) {
            // jump to target [offset 6]
        }
        String var30 = this.Y.d();
        int var31 = this.Y.h();
        String var32 = this.Y.k();
        this.q.c(i.Q0, var30, var31, var32, this.q);
        return;
    }
}
