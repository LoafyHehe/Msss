// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a implements Runnable {

    public final long X;
    public final v0 Y;
    public final String q;

    public a(v0 p0, String p1, long p2) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        return;
    }

    public final void run() {
        this.Y.i();
        k.d(this.q);
        boolean var1 = this.Y.Y.isEmpty();
        if (var1) {
            this.Y.Z = this.X;
        }
        Object var2 = this.Y.Y.get(this.q);
        if (var2 != null) {
            int var3 = var2.intValue();
            Integer var4 = Integer.valueOf((var3 + 1));
            Object var5 = this.Y.Y.put(this.q, var4);
            return;
        }
        if (this.Y.Y.Y >= 100) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.r0.a("Too many ads visible");
            return;
        }
        Integer var6 = Integer.valueOf(1);
        Object var7 = this.Y.Y.put(this.q, var6);
        Long var8 = Long.valueOf(this.X, r5);
        Object var9 = this.Y.X.put(this.q, var8);
        return;
    }
}
