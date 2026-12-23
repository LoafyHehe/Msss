// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.c0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import ax.nl.a;
import ax.nl.h;
import ax.nl.i;
import ax.nl.x;
import ax.y6.z0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

class c0$b implements i {

    final a a;
    final int b;
    final z0 c;
    final AtomicBoolean d;
    final AtomicInteger e;
    final c$a f;
    final Activity g;
    final c0 h;

    public c0$b(c0 p0, a p1, int p2, z0 p3, AtomicBoolean p4, AtomicInteger p5, c$a p6, Activity p7) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p0;
        super();
        return;
    }

    public void a(h p0, Throwable p1) {
        c0.p0(this.h, 0, 0);
        if ((p1 instanceof b) == null || (p1 instanceof b) == 0) {
            // jump to target [offset 14]
        }
        int var5 = p1.a();
        if (var5 != 2095) {
            // jump to target [offset 4]
        }
        boolean var9 = this.d.compareAndSet(0, 1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 24]
        }
        this.e.set(2);
        c0$b$b var14 = new c0$b$b(this, 0, this.g, this.f, this.b);
        this.h.i0(var14);
        return;
        int var17 = this.e.get();
        b var18 = c.q("PCloud onConnectResult Twice 2");
        StringBuilder var19 = new StringBuilder("called:");
        StringBuilder var20 = var19.append(var17);
        String var21 = var19.toString();
        b var22 = var18.g(var21);
        var22.h();
        return;
    }

    public void b(h p0, Object p1) {
        this.c(p0, p1);
        return;
    }

    public void c(h p0, x p1) {
        c0.p0(this.h, this.a, p1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 32]
        }
        Context var5 = this.h.p();
        c0$d var6 = c0.A0(var5);
        boolean var7 = var6.A(this.b, p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 14]
        }
        c0$b$a var11 = new c0$b$a(this, this.c);
        this.h.i0(var11);
        boolean var13 = this.d.compareAndSet(0, 1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 14]
        }
        this.e.set(1);
        this.h.g0(this.f, 1, 0);
        return;
        int var20 = this.f.get();
        b var21 = c.q("PCloud onConnectResult Twice 1");
        StringBuilder var22 = new StringBuilder("called:");
        StringBuilder var23 = var22.append(var20);
        String var24 = var22.toString();
        b var25 = var21.g(var24);
        var25.h();
        return;
    }
}
