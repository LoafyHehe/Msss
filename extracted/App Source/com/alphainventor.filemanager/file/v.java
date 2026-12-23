// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        w var2 = new w(this, var1, 0);
        return var2;
    }

    public t C0(File p0, o0 p1, boolean p2) {
        w var1 = new w(this, p0, p1);
        return var1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 88]
        }
        Context var5 = this.p();
        r var6 = r.C(var5, 0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 18]
        }
        Object var10 = var6.l();
        b var11 = b.k();
        List var12 = var11.g(p0);
        return var12;
        j var14 = new j("New files exception : scanTask");
        throw var14;
        var14.printStackTrace();
        b var17 = c.h();
        b var18 = var17.d("NF2L");
        b var19 = var18.l(var14);
        var19.h();
        a.m("New files exception 2");
        return 0;
        "New files exception 2".printStackTrace();
        b var24 = c.h();
        b var25 = var24.d("NF1L");
        b var26 = var25.l("New files exception 2");
        var26.h();
        a.m("New files exception 1");
        return 0;
        b var30 = c.h();
        b var31 = var30.d("NF3L:");
        String var32 = "New files exception 1".v();
        b var33 = var31.g(var32);
        var33.h();
        a.m("New files not reachable");
        return 0;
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
        p.Z1(this, p0);
        return;
    }

    public boolean X1(j p0) {
        return 1;
    }
}
