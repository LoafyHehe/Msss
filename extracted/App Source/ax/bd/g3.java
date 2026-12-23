// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class g3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public g3(e4 p0, l9 p1) {
        this.q = 0;
        new Object();
        new Object().X = p1;
        new Object().Y = p0;
        return;
    }

    public g3(q7 p0, b9 p1, Runnable p2) {
        this.q = 2;
        new Object();
        new Object().X = p1;
        new Object().Y = p2;
        return;
    }

    public g3(z5 p0, Bundle p1) {
        this.q = 1;
        new Object();
        new Object().X = p0;
        new Object().Y = p1;
        return;
    }

    public final void run() {
        this.X.A();
        z2 var2 = this.X.c();
        var2.i();
        if (this.X.y0 != null && this.X.y0 != 0) {
            // jump to target [offset 9]
        }
        new ArrayList();
        this.X.y0 = new ArrayList();
        boolean var9 = new ArrayList().add(this.Y);
        this.X.q();
        return;
        boolean var12 = this.Y.isEmpty();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        d3.k(this.X.q.n0);
        Bundle var17 = this.X.q.n0.H0.a();
        new Bundle(var17);
        Set var19 = this.Y.keySet();
        Iterator var20 = var19.iterator();
        boolean var21 = var20.hasNext();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 112]
        }
        Object var25 = var20.next();
        Object var26 = this.Y.get(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 55]
        }
        if ((var26 instanceof String) != null && (var26 instanceof String) != 0) {
            // jump to target [offset 51]
        }
        if ((var26 instanceof Long) != null && (var26 instanceof Long) != 0) {
            // jump to target [offset 47]
        }
        if ((var26 instanceof Double) != null && (var26 instanceof Double) != 0) {
            // jump to target [offset 43]
        }
        d3.k(this.X.q.r0);
        boolean var40 = j9.s0(var26);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 21]
        }
        j9.y(this.X.F0, 0, 27, 0, 0, 0);
        d3.m(this.X.q.o0);
        this.X.q.o0.t0.c("Invalid default event parameter type. Name, value", 0, 27);
        boolean var47 = j9.I(this.X.q.o0.t0);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 13]
        }
        d3.m(this.X.q.o0);
        this.X.q.o0.t0.b(this.X.q.o0.t0, "Invalid default event parameter name. Name");
        if (this.X.q.o0.t0 != null && this.X.q.o0.t0 != 0) {
            // jump to target [offset 6]
        }
        new Bundle(var17).remove(this.X.q.o0.t0);
        d3.k(this.X.q.r0);
        Class var58 = this.X.q.Z.getClass();
        boolean var59 = this.X.q.r0.t0("param", this.X.q.o0.t0, 500, this.X.q.o0.t0);
        if (var59 == null || var59 == 0) {
            // jump to target [offset -110]
        }
        this.X.q.r0.x(new Bundle(var17), this.X.q.o0.t0, this.X.q.o0.t0);
        d3.k(this.X.q.r0);
        d3.k(this.X.q.Z.q.r0);
        boolean var66 = this.X.q.Z.q.r0.P(201500000);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 5]
        }
        int var70 = new Bundle(var17).size();
        if (var70 > 25) {
            // jump to target [offset 3]
        }
        Set var74 = new Bundle(var17).keySet();
        new TreeSet(var74);
        Iterator var76 = new TreeSet(var74).iterator();
        boolean var77 = var76.hasNext();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 18]
        }
        Object var81 = var76.next();
        if ("param" <= 25) {
            // jump to target [offset 5]
        }
        new Bundle(var17).remove(var81);
        d3.k(this.X.q.r0);
        j9.y(this.X.F0, 0, 26, 0, 0, 0);
        d3.m(this.X.q.o0);
        this.X.q.o0.t0.a("Too many default event parameters set. Discarding beyond event parameter limit");
        d3.k(this.X.q.n0);
        this.X.q.n0.H0.b(new Bundle(var17));
        boolean var92 = this.Y.isEmpty();
        if (var92 == null || var92 == 0) {
            // jump to target [offset 13]
        }
        boolean var96 = this.X.q.Z.s(0, a1.X0);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 9]
        }
        k7 var100 = this.X.q.o();
        var100.n(new Bundle(var17));
        return;
        0.e.A();
        z2 var104 = 0.e.c();
        var104.i();
        0.e.l0();
        k.g(new Bundle(var17));
        k.d(new Bundle(var17).q);
        l var109 = 0.e.e0();
        boolean var110 = var109.s(0, a1.A0);
        if (var110 == null || var110 == 0) {
            // jump to target [offset 51]
        }
        c var114 = 0.e.g();
        Class var115 = var114.getClass();
        long var116 = System.currentTimeMillis();
        l var117 = 0.e.e0();
        int var118 = var117.q(0, a1.j0);
        l var119 = 0.e.e0();
        Object var120 = a1.e.a(0);
        // ... (81 additional opcodes)
    }
}
