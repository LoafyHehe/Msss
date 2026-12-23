// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d3.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d3;

public abstract class a implements e {

    private final long b;
    private final long c;
    private long d;

    public a(long p0, long p1) {
        new Object();
        new Object().b = p0;
        new Object().c = p1;
        new Object().f();
        return;
    }

    public final void c() {
        if (r4 < 0) {
            // jump to target [offset 9]
        }
        if (r4 > 0) {
            // jump to target [offset 3]
        }
        return;
        u.q();
        return;
    }

    public final long d() {
        return this.d;
    }

    public boolean e() {
        if (r4 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void f() {
        this.d = this.b;
        return;
    }

    public boolean next() {
        this.d = this.d;
        boolean var2 = this.e();
        return var2;
    }
}
