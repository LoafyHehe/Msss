// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.List;

public class o extends s {

    public o() {
        super();
        return;
    }

    public j A(String p0) {
        File var1 = new File(p0);
        t var2 = new t(this, var1, 0);
        return var2;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 75]
        }
        a var5 = a.U(p0);
        boolean var6 = var5.q0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 16]
        }
        var5.f(1, 0, 0);
        j var11 = new j("Cancelled", var5);
        throw var11;
        List var13 = var5.V();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 40]
        }
        ArrayList var17 = new ArrayList();
        Iterator var18 = var13.iterator();
        boolean var19 = var18.hasNext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 24]
        }
        Object var23 = var18.next();
        String var24 = var23.a();
        String var25 = var5.B(var24);
        j var26 = this.A(var25);
        boolean var27 = var17.add(var26);
        return var17;
        e.n();
        return var17;
        List var31 = super.D(var5, var18);
        return var31;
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
        if (var5 == null || var5 == 0) {
            // jump to target [offset 44]
        }
        List var9 = var4.V();
        int var10 = var9.size();
        if (0 >= var10) {
            // jump to target [offset 33]
        }
        Object var14 = var9.get(0);
        String var15 = var14.a();
        String var16 = var4.B(var15);
        String var17 = p0.v();
        boolean var18 = var16.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 6]
        }
        Object var22 = var9.remove(0);
        return;
        return;
    }
}
