// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.List;

public class n extends s {

    public n() {
        super();
        return;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 93]
        }
        a var5 = a.U(p0);
        boolean var6 = var5.q0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 17]
        }
        var5.f(1, 0, 0);
        j var11 = new j("Cancelled", p0);
        throw var11;
        List var13 = var11.W();
        ArrayList var14 = new ArrayList(var13);
        ArrayList var15 = new ArrayList();
        int var16 = p0.C();
        o0 var17 = a.r(var16);
        int var18 = var14.size();
        if (0 >= var18) {
            // jump to target [offset 38]
        }
        Object var22 = var14.get(0);
        String var23 = var22.a();
        String var24 = var11.B(var23);
        File var25 = new File(var24);
        t var26 = new t(this, var25, var17);
        boolean var27 = var26.h();
        if (var27 == null || var27 == 0) {
            // jump to target [offset -32]
        }
        boolean var31 = var15.add(var26);
        return var15;
        List var33 = super.D(var17, var11);
        return var33;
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
        long var1 = p0.i();
        super.Q(p0);
        int var3 = this.t();
        o0 var4 = a.r(var3);
        a var5 = a.T(var4);
        boolean var6 = var5.q0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 47]
        }
        List var10 = var5.W();
        int var11 = var10.size();
        if (0 >= var11) {
            // jump to target [offset 36]
        }
        Object var15 = var10.get(0);
        String var16 = var15.a();
        String var17 = var5.B(var16);
        String var18 = p0.v();
        boolean var19 = var17.equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 9]
        }
        Object var23 = var10.remove(0);
        var5.T0(var1, r1);
        return;
        return;
    }
}
