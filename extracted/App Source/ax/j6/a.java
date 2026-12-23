// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j6.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j6;

public final class a implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public a(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        i$a.f(this.X, this.Y);
        return;
        d.a(this.X, this.Y);
        return;
        if (this.X.p0 == null || this.X.p0 == 0) {
            // jump to target [offset 18]
        }
        Class var8 = this.X.q0.getClass();
        new c$a$b();
        boolean var10 = this.X.q0.i(new c$a$b());
        boolean var11 = this.X.q0.k(new c$a$b());
        return;
        throw m.a;
    }
}
