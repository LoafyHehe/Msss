// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e6.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e6;

public final class a implements Runnable {

    public final b X;
    public final String q;

    public a(b p0, String p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        z var1 = this.X.q.f.c(this.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 45]
        }
        boolean var5 = var1.b();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 39]
        }
        p var9 = b.c(var1);
        Object var10 = this.X.o0.put(var9, var1);
        boolean var11 = this.X.p0.add(var1);
        this.X.q0.d(this.X.p0);
        return;
        throw this.X.p0;
        return;
    }
}
