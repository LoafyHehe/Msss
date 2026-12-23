// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.List;

public class h extends s {

    public h() {
        super();
        return;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 155]
        }
        int var5 = this.t();
        o0 var6 = a.r(var5);
        a var7 = a.T(var6);
        boolean var8 = var7.q0();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 16]
        }
        var7.f(1, 0, 0);
        j var13 = new j("Cancelled", var8);
        throw var13;
        i var15 = this.u();
        if (var15 != i.u1) {
            // jump to target [offset 7]
        }
        c var19 = var13.N();
        c var20 = var19.K();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 98]
        }
        ArrayList var24 = new ArrayList();
        int var25 = var8.C();
        o0 var26 = a.r(var25);
        List var27 = var20.a();
        ArrayList var28 = new ArrayList(var27);
        int var29 = var28.size();
        if (0 >= var29) {
            // jump to target [offset 67]
        }
        Object var33 = var28.get(0);
        List var34 = var33.b();
        ArrayList var35 = new ArrayList(var34);
        int var36 = var35.size();
        if (0 >= var36) {
            // jump to target [offset 42]
        }
        Object var40 = var35.get(0);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 31]
        }
        File var44 = new File(var40.a);
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        r var48 = new r(this, var44, var26, 0, 0);
        boolean var49 = var48.h();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        boolean var53 = var24.add(var48);
        return var24;
        e.n();
        return 0;
        List var57 = super.D(var28, 0);
        return var57;
    }

    public String F(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = e0.b0(0);
        return var5;
    }

    public void Q(j p0) {
        super.Q(p0);
        int var2 = this.t();
        o0 var3 = a.r(var2);
        a var4 = a.T(var3);
        boolean var5 = var4.q0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        c var9 = var4.N();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        String var13 = p0.v();
        var9.e(var13);
        c var15 = var4.K();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var20 = p0.v();
        var15.e(var20);
        return;
    }
}
