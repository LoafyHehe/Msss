// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.o0;
import java.util.logging.Logger;

public class e0 extends t {

    private static final Logger j1;
    private boolean b1;
    private String c1;
    private String d1;
    private String e1;
    private String f1;
    private boolean g1;
    private long h1;
    private long i1;

    static {
        Logger var1 = Logger.getLogger("FileManager.RecycleBinFileInfo");
        e0.j1 = var1;
        return;
    }

    public e0(d0 p0, t p1, o0 p2, boolean p3) {
        File var1 = p1.w0();
        super(p0, var1, p2);
        this.b1 = p3;
        String var2 = p1.v();
        this.c1 = var2;
        this.u1(p1);
        return;
    }

    private void u1(j p0) {
        String var1 = p0.s();
        int var2 = var1.indexOf("_");
        String var3 = var1.substring(0, var2);
        String var4 = var1.substring((var2 + 1));
        int var5 = var4.indexOf("_");
        String var6 = var4.substring(0, var5);
        String var7 = var4.substring((var5 + 1));
        int var8 = var7.indexOf("_");
        String var9 = var7.substring(0, var8);
        Long var10 = Long.valueOf(var6);
        long var11 = var10.longValue();
        this.h1 = var11;
        Long var12 = Long.valueOf(var9);
        long var13 = var12.longValue();
        this.i1 = var13;
        boolean var14 = "D".equals(var3);
        if (var14) {
            this.g1 = true;
        } else {
            this.g1 = false;
        }
        o0 var15 = this.s0();
        d0$c var16 = d0.s2(p0, var15);
        boolean var17 = var16.a();
        if (!var17) {
            StringBuilder var18 = new StringBuilder("INVALID INDEX : ");
            var18.append(var16.a);
            var18.append(",");
            var18.append(var16.b);
            String var19 = var18.toString();
            e0.j1.fine(var19);
            o0 var20 = this.s0();
            if (var20 != null) {
                StringBuilder var21 = new StringBuilder();
                o0 var22 = this.s0();
                String var23 = var22.toString();
                var21.append(var23);
                var21.append(",");
                long var24 = p0.i();
                var21.append(var24, var18);
                String var25 = var21.toString();
            } else {
                StringBuilder var26 = new StringBuilder("");
                long var27 = p0.i();
                var26.append(var27, var18);
                String var28 = var26.toString();
            }
            String var29 = "Invalid RecycleBin Index File : ".concat(var28);
            j var30 = new j(var29);
            throw var30;
        }
        this.e1 = var16.b;
        this.f1 = var16.c;
        if (var16.b != null) {
            String var31 = h1.h(var16.b);
            this.d1 = var31;
        }
        return;
    }

    public String L() {
        if (this.b1) {
            String var1 = h1.s(this.e1);
            return var1;
        }
        String var2 = super.L();
        return var2;
    }

    public long i() {
        if (this.b1) {
            return this.i1;
        }
        long var1 = super.i();
        return var1;
    }

    public boolean isDirectory() {
        if (this.b1) {
            return this.g1;
        }
        boolean var1 = super.isDirectory();
        return var1;
    }

    public long j() {
        if (this.b1) {
            return this.h1;
        }
        long var1 = super.j();
        return var1;
    }

    public int k(boolean p0) {
        if (this.b1) {
            if (p0 > 0) {
                return 1;
            }
            return -1;
        }
        int var1 = super.k(p0);
        return var1;
    }

    public String q1() {
        return this.c1;
    }

    public String r1() {
        return this.e1;
    }

    public String s1() {
        return this.f1;
    }

    public String t() {
        if (this.b1) {
            return this.d1;
        }
        String var1 = super.t();
        return var1;
    }

    public boolean t1() {
        return this.b1;
    }

    public String w() {
        if (this.b1) {
            return this.e1;
        }
        String var1 = super.w();
        return var1;
    }
}
