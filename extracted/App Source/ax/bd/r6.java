// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i1;

public final class r6 implements Runnable {

    public final String X;
    public final l9 Y;
    public final boolean Z;
    public final i1 n0;
    public final k7 o0;
    public final String q;

    public r6(k7 p0, String p1, String p2, l9 p3, boolean p4, i1 p5) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p5;
        this.o0 = p0;
        return;
    }

    public final void run() {
        Bundle var1 = new Bundle();
        if (this.o0.Z != null && this.o0.Z != 0) {
            // jump to target [offset 28]
        }
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.c("Failed to get user properties; not connected to service", this.q, this.X);
        d3.k(this.o0.q.r0);
        this.o0.q.r0.X(this.n0, var1);
        return;
        List var10 = "Failed to get user properties; not connected to service".a1(this.o0.q.r0, this.X, this.Z, this.Y);
        Bundle var11 = new Bundle();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        Iterator var15 = var10.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 42]
        }
        Object var20 = var15.next();
        if (var20.n0 == null || var20.n0 == 0) {
            // jump to target [offset 6]
        }
        var11.putString(var20.X, var20.n0);
        if (var20.Z == null || var20.Z == 0) {
            // jump to target [offset 10]
        }
        long var28 = var20.Z.longValue();
        var11.putLong(var20.X, var28, var20.Z);
        if (var28.p0 == null || var28.p0 == 0) {
            // jump to target [offset -36]
        }
        double var33 = var28.p0.doubleValue();
        var11.putDouble(var20.X, var33, var20.Z);
        this.o0.q.o0.o0.v();
        d3.k(this.o0.q.r0);
        this.o0.q.r0.X(this.n0, var11);
        return;
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.c("Failed to get user properties; remote exception", this.o0.q.r0, this.o0.q.o0.o0);
        d3.k(this.o0.q.r0);
        this.o0.q.r0.X(this.n0, var11);
        return;
        d3.k(this.o0.q.r0);
        this.o0.q.r0.X(this.n0, var11);
        throw this.o0.q.r0;
    }
}
