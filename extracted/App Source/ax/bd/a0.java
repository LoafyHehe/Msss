// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a0 implements Runnable {

    public final long X;
    public final v0 Y;
    public final String q;

    public a0(v0 p0, String p1, long p2) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        return;
    }

    public final void run() {
        this.Y.i();
        k.d(this.q);
        Object var1 = this.Y.Y.get(this.q);
        if (var1 != null) {
            d3.l(this.Y.q.u0);
            j6 var2 = this.Y.q.u0.o(false);
            int var3 = var1.intValue();
            if ((var3 + -1) == 0) {
                Object var4 = this.Y.Y.remove(this.q);
                Object var5 = this.Y.X.get(this.q);
                if (var5 == null) {
                    d3.m(this.Y.q.o0);
                    this.Y.q.o0.o0.a("First ad unit exposure time was never set");
                } else {
                    long var6 = var5.longValue();
                    Object var7 = this.Y.X.remove(this.q);
                    this.Y.n(this.q, (this.X - var6), var2);
                }
                boolean var8 = this.Y.Y.isEmpty();
                if (var8) {
                    if (Long.compare(this.Y.Z, 0L) == 0) {
                        d3.m(this.Y.q.o0);
                        this.Y.q.o0.o0.a("First ad exposure time was never set");
                        return;
                    }
                    this.Y.m((this.X - this.Y.Z), var2);
                    this.Y.Z = 0L;
                }
                return;
            }
            Integer var9 = Integer.valueOf((var3 + -1));
            Object var10 = this.Y.Y.put(this.q, var9);
            return;
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(this.q, "Call to endAdUnitExposure for unknown ad unit id");
        return;
    }
}
