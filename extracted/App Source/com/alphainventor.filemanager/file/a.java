// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1) {
            boolean var2 = this.B.q0();
            if (!var2) {
                this.B.f(true, null, null);
                j var4 = new j("Cancelled", var3);
                throw var4;
            }
            List var5 = this.B.P();
            ArrayList var6 = new ArrayList(var5);
            ArrayList var7 = new ArrayList();
            int var8 = var6.size();
            if (0 < var8) {
                Object var9 = var6.get(0);
                long var10 = var9.b();
                if (r7 == 0) { continue; }
                String var11 = var9.a();
                String var12 = this.B.B(var11);
                j var13 = this.A(var12);
                boolean var14 = var7.add(var13);
                continue;
            }
            return var7;
        }
        List var15 = super.D(p0, p1);
        return var15;
    }

    public String F(j p0) {
        if (p0 == null) {
            return null;
        }
        boolean var1 = p0.isDirectory();
        if (var1) {
            boolean var2 = this.X1(p0);
            if (var2) {
                String var3 = e0.X(this.A, p0);
                return var3;
            }
        }
        String var4 = e0.b0(p0);
        return var4;
    }

    public void Q(j p0) {
        boolean var1 = p0.isDirectory();
        List var2 = this.B.P();
        if (var1) {
            boolean var3 = this.X1(p0);
        } else {
        }
        if (0 != 0) {
            boolean var4 = this.B.q0();
            if (var4) {
                if (var2 != null) {
                    int var5 = var2.size();
                    if (0 < var5) {
                        Object var6 = var2.get(0);
                        String var7 = var6.a();
                        String var8 = this.B.B(var7);
                        String var9 = p0.v();
                        boolean var10 = var8.equals(var9);
                        if (var10) {
                            long var11 = var6.b();
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        super.Q(p0);
        if (0 != 0) {
            boolean var12 = this.B.q0();
            if (var12) {
                if (var2 != null) {
                    int var13 = var2.size();
                    if (0 < var13) {
                        Object var14 = var2.get(0);
                        String var15 = var14.a();
                        String var16 = this.B.B(var15);
                        String var17 = p0.v();
                        boolean var18 = var16.equals(var17);
                        if (var18) {
                            Object var19 = var2.remove(0);
                            this.B.S0(0L, r4);
                            return;
                        }
                        continue;
                    }
                }
            }
        }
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
        int var1 = this.t();
        o0 var2 = a.r(var1);
        this.A = var2;
        a var3 = a.T(var2);
        this.B = var3;
        return;
    }
}
