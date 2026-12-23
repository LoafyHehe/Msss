// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.o6.a;
import ax.x6.o0;
import java.util.List;

public class a extends s {

    o0 A;
    a B;

    public a() {
        super();
        return;
    }

    public static boolean Y1(j p0) {
        int var1 = p0.C();
        o0 var2 = a.r(var1);
        String var3 = p0.v();
        String var4 = h1.w(var2, var3, Boolean.TRUE);
        boolean var5 = b.Q(var4);
        return var5;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 87]
        }
        boolean var5 = this.B.q0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 19]
        }
        this.B.f(1, 0, 0);
        j var10 = new j("Cancelled", this.B);
        throw var10;
        List var12 = this.B.P();
        ArrayList var13 = new ArrayList(var12);
        ArrayList var14 = new ArrayList();
        int var15 = var13.size();
        if (0 >= var15) {
            // jump to target [offset 38]
        }
        Object var19 = var13.get(0);
        long var20 = var19.b();
        if (r7 == null || r7 == 0) {
            // jump to target [offset -18]
        }
        String var24 = var19.a();
        String var25 = this.B.B(var24);
        j var26 = this.A(var25);
        boolean var27 = var14.add(var26);
        return var14;
        List var29 = super.D(var13, var14);
        return var29;
    }

    public String F(j p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = 0.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        boolean var9 = this.X1(0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        String var13 = e0.X(this.A, 0);
        return var13;
        String var15 = e0.b0(var13);
        return var15;
    }

    public void Q(j p0) {
        boolean var1 = p0.isDirectory();
        List var2 = this.B.P();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        boolean var6 = this.X1(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 53]
        }
        boolean var10 = this.B.q0();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 45]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 43]
        }
        int var17 = var2.size();
        if (0 >= var17) {
            // jump to target [offset 36]
        }
        Object var21 = var2.get(0);
        String var22 = var21.a();
        String var23 = this.B.B(var22);
        String var24 = p0.v();
        boolean var25 = var23.equals(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 7]
        }
        long var29 = var21.b();
        super.Q(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 56]
        }
        boolean var34 = this.B.q0();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 48]
        }
        if (var2 == null || var2 == 0) {
            // jump to target [offset 46]
        }
        int var41 = var2.size();
        if (0 >= var41) {
            // jump to target [offset 40]
        }
        Object var45 = var2.get(0);
        String var46 = var45.a();
        String var47 = this.B.B(var46);
        String var48 = p0.v();
        boolean var49 = var47.equals(var48);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 11]
        }
        Object var53 = var2.remove(0);
        this.B.S0(0L, var21);
        return;
        return;
    }

    public boolean X1(j p0) {
        String var1 = p0.v();
        String var2 = h1.w(this.A, var1, Boolean.TRUE);
        boolean var3 = b.Q(var2);
        return var3;
    }

    public void Z(Context p0, o0 p1) {
        super.Z(p0, p1);
        int var2 = this.t();
        o0 var3 = a.r(var2);
        this.A = var3;
        a var5 = a.T(var3);
        this.B = var5;
        return;
    }
}
