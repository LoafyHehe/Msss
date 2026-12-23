// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.o0;
import java.io.File;
import java.util.List;

public class v extends p {

    public v() {
        super();
        return;
    }

    public j A(String p0) {
        File var1 = new File(p0);
        w var2 = new w(this, var1, null);
        return var2;
    }

    public t C0(File p0, o0 p1, boolean p2) {
        w var1 = new w(this, p0, p1);
        return var1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1) {
            Context var2 = this.p();
            r var3 = r.C(var2, null);
            if (var3 != null) {
                Object var4 = var3.l();
                b var5 = b.k();
                List var6 = var5.g(p0);
                return var6;
            } else {
                j var9 = new j("New files exception : scanTask");
                throw var9;
                var7.printStackTrace();
                b var10 = c.h();
                b var11 = var10.d("NF2L");
                b var12 = var11.l(var7);
                var12.h();
                a.m("New files exception 2");
                return null;
            }
            var8.printStackTrace();
            b var13 = c.h();
            b var14 = var13.d("NF1L");
            b var15 = var14.l(var8);
            var15.h();
            a.m("New files exception 1");
            return null;
        }
        b var16 = c.h();
        b var17 = var16.d("NF3L:");
        String var18 = p0.v();
        b var19 = var17.g(var18);
        var19.h();
        a.m("New files not reachable");
        return null;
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
        p.Z1(this, p0);
        return;
    }

    public boolean X1(j p0) {
        return true;
    }
}
