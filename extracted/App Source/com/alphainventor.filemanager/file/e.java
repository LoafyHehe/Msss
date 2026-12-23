// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.o;
import java.util.List;
import java.util.Map;

public class e extends o {

    k h;
    private int i;
    private int j;
    private long k;
    private long l;
    private e$b m;
    private List n;
    private Map o;
    private boolean p;
    private e$c q;

    public e(e$c p0, k p1, List p2, boolean p3, e$b p4) {
        super(o$e.n0);
        HashMap var2 = new HashMap();
        this.o = var2;
        this.q = p0;
        this.h = p1;
        this.m = p4;
        this.n = p2;
        this.p = p3;
        return;
    }

    private void A(j p0, e$a p1) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p0);
        boolean var3 = var1.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 123]
        }
        Object var7 = var1.pop();
        boolean var8 = this.isCancelled();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 108]
        }
        if (this.q != e$c.q) {
            // jump to target [offset 8]
        }
        boolean var15 = var7.g();
        boolean var16 = var7.isDirectory();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 60]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 58]
        }
        this.i = this.i;
        p1.a = p1.a;
        this.z();
        List var26 = this.h.f0(var7);
        Iterator var27 = var26.iterator();
        boolean var28 = var27.hasNext();
        if (var28 == null || var28 == 0) {
            // jump to target [offset -67]
        }
        Object var32 = var27.next();
        if (this.p == null || this.p == 0) {
            // jump to target [offset 11]
        }
        boolean var36 = d0.n2(var32);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        Object var40 = var1.push(var32);
        var27.printStackTrace();
        long var42 = var27.i();
        this.j = this.j;
        p1.b = p1.b;
        this.k = this.k;
        p1.c = p1.c;
        this.z();
        b.j();
        return;
    }

    private void z() {
        long var1 = System.currentTimeMillis();
        if (r6 <= 0) {
            // jump to target [offset 10]
        }
        this.l = var1;
        this.v(new Void[0]);
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.w(p0);
        return var1;
    }

    public void o() {
        this.h.k0(0);
        return;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public void r() {
        this.h.n0();
        return;
    }

    public void s(Object[] p0) {
        this.y(p0);
        return;
    }

    public Void w(Void[] p0) {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 71]
        }
        boolean var4 = this.h.a();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 65]
        }
        i var8 = this.h.S();
        if (var8 == i.P0) {
            // jump to target [offset 55]
        }
        i var12 = this.h.S();
        if (var12 == i.Q0) {
            // jump to target [offset 45]
        }
        b var16 = l.d("DIRECTORY SCAN DISCONNECTED");
        StringBuilder var17 = new StringBuilder("location:");
        i var18 = this.h.S();
        StringBuilder var19 = var17.append(var18);
        StringBuilder var20 = var17.append(",scanType:");
        StringBuilder var21 = var17.append(this.q);
        String var22 = var17.toString();
        b var23 = var16.g(var22);
        var23.h();
        Iterator var25 = this.n.iterator();
        boolean var26 = var25.hasNext();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 45]
        }
        Object var30 = var25.next();
        boolean var31 = t.T1();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 12]
        }
        if ((var30 instanceof t) == null || (var30 instanceof t) == 0) {
            // jump to target [offset 8]
        }
        var30.k1();
        boolean var39 = var30.h();
        e$a var40 = new e$a();
        this.A(var30, var40);
        String var42 = var30.H();
        Object var43 = this.o.put(var42, var40);
        this.v(new Void[0]);
        return 0;
    }

    public void x(Void p0) {
        this.h.k0(0);
        this.m.a(this.i, this.j, this.k, r5, this.o);
        return;
    }

    public void y(Void[] p0) {
        this.m.b(this.i, this.j, this.k, r3);
        return;
    }
}
