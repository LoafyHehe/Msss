// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1) {
            int var2 = this.t();
            o0 var3 = a.r(var2);
            a var4 = a.T(var3);
            boolean var5 = var4.q0();
            if (!var5) {
                var4.f(true, null, null);
                j var7 = new j("Cancelled", var6);
                throw var7;
            }
            i var8 = this.u();
            if (var8 == i.u1) {
                c var9 = var4.N();
            } else {
                c var10 = var4.K();
            }
            if (var10 != null) {
                ArrayList var11 = new ArrayList();
                int var12 = p0.C();
                o0 var13 = a.r(var12);
                List var14 = var10.a();
                ArrayList var15 = new ArrayList(var14);
                int var16 = var15.size();
                if (0 < var16) {
                    Object var17 = var15.get(0);
                    List var18 = var17.b();
                    ArrayList var19 = new ArrayList(var18);
                    int var20 = var19.size();
                    if (0 < var20) {
                        Object var21 = var19.get(0);
                        if (var21 != null) {
                            File var22 = new File(var21.a);
                            if (0 == 0) {
                            } else {
                                continue;
                            }
                            r var23 = new r(this, var22, var13, 0, true);
                            boolean var24 = var23.h();
                            if (var24) {
                                boolean var25 = var11.add(var23);
                            }
                        }
                        continue;
                    }
                    continue;
                }
                return var11;
            }
            e.n();
            return null;
        }
        List var26 = super.D(p0, p1);
        return var26;
    }

    public String F(j p0) {
        if (p0 == null) {
            return null;
        }
        String var1 = e0.b0(p0);
        return var1;
    }

    public void Q(j p0) {
        super.Q(p0);
        int var1 = this.t();
        o0 var2 = a.r(var1);
        a var3 = a.T(var2);
        boolean var4 = var3.q0();
        if (!var4) {
        } else {
            c var5 = var3.N();
            if (var5 == null) {
            } else {
                String var6 = p0.v();
                var5.e(var6);
                c var7 = var3.K();
                if (var7 != null) { break; }
            }
        }
        return;
        String var8 = p0.v();
        var7.e(var8);
        return;
    }
}
