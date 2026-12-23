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
        if (this.o0.Z == null) {
            d3.m(this.o0.q.o0);
            this.o0.q.o0.o0.c("Failed to get user properties; not connected to service", this.q, this.X);
            d3.k(this.o0.q.r0);
            this.o0.q.r0.X(this.n0, var1);
            return;
        } else {
            List var4 = this.o0.Z.a1(this.q, this.X, this.Z, this.Y);
            Bundle var5 = new Bundle();
            if (var4 == null) {
            } else {
                Iterator var6 = var4.iterator();
                boolean var7 = var6.hasNext();
                if (var7) {
                    Object var8 = var6.next();
                    if (var8.n0 != null) {
                        var5.putString(var8.X, var8.n0);
                        continue;
                    }
                    if (var8.Z != null) {
                        long var9 = var8.Z.longValue();
                        var5.putLong(var8.X, var9, var8.Z);
                        continue;
                    }
                    if (var8.p0 == null) { continue; }
                    double var10 = var8.p0.doubleValue();
                    var5.putDouble(var8.X, var10, var8.Z);
                    continue;
                }
            }
            this.o0.v();
            d3.k(this.o0.q.r0);
            this.o0.q.r0.X(this.n0, var5);
            return;
        }
        d3.m(this.o0.q.o0);
        this.o0.q.o0.o0.c("Failed to get user properties; remote exception", var2, var3);
        d3.k(this.o0.q.r0);
        this.o0.q.r0.X(this.n0, var1);
        return;
        d3.k(this.o0.q.r0);
        this.o0.q.r0.X(this.n0, var1);
        throw var2;
    }
}
