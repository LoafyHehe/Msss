// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class u7 extends y {

    public final v7 e;

    public u7(v7 p0, h4 p1) {
        this.e = p0;
        super(p1);
        return;
    }

    public final void a() {
        this.e.d.i();
        Class var1 = this.e.d.q.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        boolean var3 = this.e.a(var2, r3, false, 0);
        d3.j(this.e.d.q.w0);
        Class var4 = this.e.d.q.t0.getClass();
        long var5 = SystemClock.elapsedRealtime();
        this.e.d.q.w0.l(var5, var2);
        return;
    }
}
