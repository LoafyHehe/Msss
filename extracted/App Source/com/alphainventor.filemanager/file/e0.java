// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        String var4 = p1.v();
        this.c1 = var4;
        this.u1(p1);
        return;
    }

    private void u1(j p0) {
        String var1 = p0.s();
        int var2 = var1.indexOf("_");
        String var3 = var1.substring(0, var2);
        String var4 = var1.substring(var2);
        int var5 = var4.indexOf("_");
        String var6 = var4.substring(0, var5);
        String var7 = var4.substring(var5);
        int var8 = var7.indexOf("_");
        String var9 = var7.substring(0, var8);
        Long var10 = Long.valueOf(var6);
        long var11 = var10.longValue();
        this.h1 = var11;
        Long var13 = Long.valueOf(var9);
        long var14 = var13.longValue();
        this.i1 = var14;
        boolean var16 = "D".equals(var3);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        this.g1 = 1;
        this.g1 = 0;
        o0 var22 = this.s0();
        d0$c var23 = d0.s2(p0, var22);
        boolean var24 = var23.a();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 100]
        }
        StringBuilder var28 = new StringBuilder("INVALID INDEX : ");
        StringBuilder var29 = var28.append(var23.a);
        StringBuilder var30 = var28.append(",");
        StringBuilder var31 = var28.append(var23.b);
        String var32 = var28.toString();
        e0.j1.fine(var32);
        o0 var34 = this.s0();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 33]
        }
        StringBuilder var38 = new StringBuilder();
        o0 var39 = this.s0();
        String var40 = var39.toString();
        StringBuilder var41 = var38.append(var40);
        StringBuilder var42 = var38.append(",");
        long var43 = p0.i();
        StringBuilder var44 = var38.append(var43, var28);
        String var45 = var38.toString();
        StringBuilder var46 = new StringBuilder("");
        long var47 = var45.i();
        StringBuilder var48 = var46.append(var47, var28);
        String var49 = var46.toString();
        String var50 = "Invalid RecycleBin Index File : ".concat(var49);
        j var51 = new j(var50);
        throw var51;
        this.e1 = var51.b;
        this.f1 = var51.c;
        if (var51.b == null || var51.b == 0) {
            // jump to target [offset 8]
        }
        String var58 = h1.h(var51.b);
        this.d1 = var58;
        return;
    }

    public String L() {
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 9]
        }
        String var4 = h1.s(this.e1);
        return var4;
        String var6 = super.L();
        return var6;
    }

    public long i() {
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 5]
        }
        return this.i1;
        long var5 = super.i();
        return var5;
    }

    public boolean isDirectory() {
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 5]
        }
        return this.g1;
        boolean var5 = super.isDirectory();
        return var5;
    }

    public long j() {
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 5]
        }
        return this.h1;
        long var5 = super.j();
        return var5;
    }

    public int k(boolean p0) {
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 14]
        }
        if (p0 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return -1;
        int var9 = super.k(-1);
        return var9;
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
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 5]
        }
        return this.d1;
        String var5 = super.t();
        return var5;
    }

    public boolean t1() {
        return this.b1;
    }

    public String w() {
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 5]
        }
        return this.e1;
        String var5 = super.w();
        return var5;
    }
}
