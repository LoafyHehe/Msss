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
        super();
        this.b = p0;
        this.c = p1;
        this.f();
        return;
    }

    public final void c() {
        if (Long.compare(this.d, this.b) >= 0) {
            if (Long.compare(this.d, this.c) <= 0) {
                return;
            }
        }
        u.q();
        return;
    }

    public final long d() {
        return this.d;
    }

    public boolean e() {
        if (Long.compare(this.d, this.c) > 0) {
            return true;
        }
        return false;
    }

    public void f() {
        this.d = (this.b - 1L);
        return;
    }

    public boolean next() {
        this.d = (this.d + 1L);
        boolean var1 = this.e();
        return (!var1);
    }
}
