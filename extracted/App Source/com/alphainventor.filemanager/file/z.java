// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.nk.a;
import ax.pk.d1;
import ax.q7.c;
import ax.rk.b;
import java.util.List;

public class z {

    private final y$a a;
    private final int b;
    private final c c;
    ax.nk.e d;
    int e;
    long f;
    private final b g;
    private final int h;
    private int i;

    public z(String p0, d1 p1, List p2, y$a p3, int p4, c p5, int p6, int p7, long p8, ax.nk.e p9) {
        super();
        this.a = p3;
        this.b = p4;
        this.c = p5;
        this.d = p9;
        this.f = p8;
        this.e = p7;
        this.i = 0;
        this.h = p6;
        z$a var1 = new z$a(this, p0, p1, p2, ax.pk.e.class);
        this.g = var1;
        var1.s(k.n0);
        Integer var2 = Integer.valueOf(p7);
        Integer var3 = Integer.valueOf(((p7 + p4) - 1));
        Long var4 = Long.valueOf(p8, r3);
        new Object[3][0] = var2;
        new Object[3][1] = var3;
        new Object[3][2] = var4;
        String var5 = String.format(Locale.US, "bytes %1$d-%2$d/%3$d", new Object[3]);
        var1.addHeader("Content-Range", var5);
        return;
    }

    public ax.pk.e a(a p0) {
        if (this.i < this.h) {
            Thread.sleep(((this.h * this.i) * this.i), r4);
            f var2 = this.g.l();
            b var3 = var2.a();
            var3.b("Exception while waiting upload file retry", var1);
            z$b var4 = new z$b(this);
            f var5 = this.g.l();
            n var6 = var5.b();
            OneDriveFileHelper$i var7 = new OneDriveFileHelper$i(this.a.b, this.b, r8, this.c, var4);
            Object var8 = var6.c(this.g, ax.pk.e.class, var7, p0);
            f var10 = this.g.l();
            b var11 = var10.a();
            var11.a("Request failed with, retry if necessary.");
            if (var8 != null) {
                boolean var12 = var8.a();
                if (var12) {
                    return var8;
                }
            }
            if (var8 != null) {
                boolean var13 = var8.d();
                if (var13) {
                    d var14 = var8.b();
                }
            }
            if (this.c != null) {
                boolean var15 = this.c.isCancelled();
                if (var15) {
                } else {
                    boolean var16 = this.a.a.a();
                    if (!var16) {
                    } else {
                        this.a.b.close();
                        InputStream var17 = this.a.a.c(this.e, var7);
                        this.a.b = var17;
                        this.i = (this.i + this.i);
                        continue;
                    }
                }
            }
        }
        if (0 != 0) {
            StringBuilder var18 = new StringBuilder("Upload session failed too many times (");
            String var19 = 0.getMessage();
            var18.append(var19);
            var18.append(")");
            String var20 = var18.toString();
        } else {
        }
        d var21 = new d("Upload session failed too many times.", null, ax.ok.e.r1);
        ax.pk.e var22 = new ax.pk.e(var21);
        return var22;
    }
}
