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
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p0;
        return;
    }

    public final void run() {
        this.Y.i();
        k.d(this.q);
        boolean var3 = this.Y.Y.isEmpty();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 4]
        }
        this.Y.Z = this.X;
        Object var8 = this.Y.Y.get(this.q);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 15]
        }
        int var12 = var8.intValue();
        Integer var13 = Integer.valueOf(var12);
        Object var14 = this.Y.Y.put(this.q, var13);
        return;
        if (this.Y.Y.Y < 100) {
            // jump to target [offset 19]
        }
        d3.m(var13.q.o0);
        var13.q.o0.r0.a("Too many ads visible");
        return;
        Integer var22 = Integer.valueOf(1);
        Object var23 = this.Y.Y.put("Too many ads visible", var22);
        Long var24 = Long.valueOf(this.X, r5);
        Object var25 = var13.q.o0.r0.X.put("Too many ads visible", var24);
        return;
    }
}
