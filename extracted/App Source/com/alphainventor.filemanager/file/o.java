// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        t var2 = new t(this, var1, null);
        return var2;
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
            List var6 = var2.V();
            if (var6 != null) {
                ArrayList var7 = new ArrayList();
                Iterator var8 = var6.iterator();
                boolean var9 = var8.hasNext();
                if (var9) {
                    Object var10 = var8.next();
                    String var11 = var10.a();
                    String var12 = var2.B(var11);
                    j var13 = this.A(var12);
                    boolean var14 = var7.add(var13);
                    continue;
                }
                return var7;
            }
            e.n();
            return null;
        }
        List var15 = super.D(p0, p1);
        return var15;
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
        if (var4) {
            List var5 = var3.V();
            int var6 = var5.size();
            if (0 < var6) {
                Object var7 = var5.get(0);
                String var8 = var7.a();
                String var9 = var3.B(var8);
                String var10 = p0.v();
                boolean var11 = var9.equals(var10);
                if (var11) {
                    Object var12 = var5.remove(0);
                    return;
                }
                continue;
            }
        }
        return;
    }
}
