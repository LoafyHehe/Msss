// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.nk.a;
import ax.nk.e;
import ax.pk.d1;
import ax.pk.e;
import ax.q7.c;
import ax.rk.b;
import java.util.List;

public class z {

    private final y$a a;
    private final int b;
    private final c c;
    e d;
    int e;
    long f;
    private final b g;
    private final int h;
    private int i;

    public z(String p0, d1 p1, List p2, y$a p3, int p4, c p5, int p6, int p7, long p8, e p9) {
        super();
        this.a = p3;
        this.b = p4;
        this.c = p5;
        this.d = p9;
        this.f = p8;
        this.e = p7;
        this.i = 0;
        this.h = p6;
        z$a var10 = new z$a(this, p0, p1, p2, e.class);
        this.g = var10;
        var10.s(k.n0);
        Integer var13 = Integer.valueOf(p7);
        Integer var14 = Integer.valueOf(p2);
        Long var15 = Long.valueOf(p8, r3);
        new Object[3][0] = var13;
        new Object[3][1] = var14;
        new Object[3][2] = var15;
        String var19 = String.format(Locale.US, "bytes %1$d-%2$d/%3$d", new Object[3]);
        var10.addHeader("Content-Range", var19);
        return;
    }

    public e a(a p0) {
        if (this.i >= this.h) {
            // jump to target [offset 157]
        }
        Thread.sleep(this.h, r4);
        f var5 = this.g.l();
        b var6 = var5.a();
        var6.b("Exception while waiting upload file retry", this.i);
        z$b var8 = new z$b(this);
        f var9 = this.g.l();
        n var10 = var9.b();
        OneDriveFileHelper$i var11 = new OneDriveFileHelper$i(this.a.b, this.b, r8, this.c, var8);
        Object var12 = var10.c(this.g, e.class, var11, p0);
        f var13 = this.g.l();
        b var14 = var13.a();
        var14.a("Request failed with, retry if necessary.");
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        boolean var19 = 0.a();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 13]
        }
        boolean var27 = 0.d();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 7]
        }
        d var31 = 0.b();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var35 = this.c.isCancelled();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        boolean var39 = this.a.a.a();
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        this.a.b.close();
        InputStream var44 = this.a.a.c(this.e, var11);
        this.a.b = var44;
        this.i = this.i;
        if (var31 == null || var31 == 0) {
            // jump to target [offset 26]
        }
        StringBuilder var50 = new StringBuilder("Upload session failed too many times (");
        String var51 = var31.getMessage();
        StringBuilder var52 = var50.append(var51);
        StringBuilder var53 = var50.append(")");
        String var54 = var50.toString();
        d var55 = new d("Upload session failed too many times.", var31, e.r1);
        e var56 = new e(var55);
        return var56;
    }
}
