// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1) {
            a var2 = a.U(p0);
            boolean var3 = var2.q0();
            if (!var3) {
                var2.f(true, null, null);
                j var5 = new j("Cancelled", var4);
                throw var5;
            }
            List var6 = var2.W();
            ArrayList var7 = new ArrayList(var6);
            ArrayList var8 = new ArrayList();
            int var9 = p0.C();
            o0 var10 = a.r(var9);
            int var11 = var7.size();
            if (0 < var11) {
                Object var12 = var7.get(0);
                String var13 = var12.a();
                String var14 = var2.B(var13);
                File var15 = new File(var14);
                t var16 = new t(this, var15, var10);
                boolean var17 = var16.h();
                if (!var17) { continue; }
                boolean var18 = var8.add(var16);
                continue;
            }
            return var8;
        }
        List var19 = super.D(p0, p1);
        return var19;
    }

    public String F(j p0) {
        if (p0 == null) {
            return null;
        }
        String var1 = e0.b0(p0);
        return var1;
    }

    public void Q(j p0) {
        long var1 = p0.i();
        super.Q(p0);
        int var2 = this.t();
        o0 var3 = a.r(var2);
        a var4 = a.T(var3);
        boolean var5 = var4.q0();
        if (var5) {
            List var6 = var4.W();
            int var7 = var6.size();
            if (0 < var7) {
                Object var8 = var6.get(0);
                String var9 = var8.a();
                String var10 = var4.B(var9);
                String var11 = p0.v();
                boolean var12 = var10.equals(var11);
                if (var12) {
                    Object var13 = var6.remove(0);
                    var4.T0(var1, r1);
                    return;
                }
                continue;
            }
        }
        return;
    }
}
