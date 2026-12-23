// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        c0.p0(this.h, null, null);
        if ((p1 instanceof b)) {
            int var1 = p1.a();
            if (var1 == 2095) {
            } else {
            }
        }
        boolean var2 = this.d.compareAndSet(false, true);
        if (var2) {
            this.e.set(2);
            c0$b$b var3 = new c0$b$b(this, false, this.g, this.f, this.b);
            this.h.i0(var3);
            return;
        }
        int var4 = this.e.get();
        b var5 = c.q("PCloud onConnectResult Twice 2");
        StringBuilder var6 = new StringBuilder("called:");
        var6.append(var4);
        String var7 = var6.toString();
        b var8 = var5.g(var7);
        var8.h();
        return;
    }

    public void b(h p0, Object p1) {
        this.c(p0, p1);
        return;
    }

    public void c(h p0, x p1) {
        c0.p0(this.h, this.a, p1);
        if (p1 != null) {
            Context var1 = this.h.p();
            c0$d var2 = c0.A0(var1);
            boolean var3 = var2.A(this.b, p1);
            if (var3) {
                c0$b$a var4 = new c0$b$a(this, this.c);
                this.h.i0(var4);
            }
        }
        boolean var5 = this.d.compareAndSet(false, true);
        if (var5) {
            this.e.set(1);
            this.h.g0(this.f, true, null);
            return;
        }
        int var6 = this.e.get();
        b var7 = c.q("PCloud onConnectResult Twice 1");
        StringBuilder var8 = new StringBuilder("called:");
        var8.append(var6);
        String var9 = var8.toString();
        b var10 = var7.g(var9);
        var10.h();
        return;
    }
}
