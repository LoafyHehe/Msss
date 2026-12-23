// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

public final class n0 {

    private final byte[] a;
    private boolean b;
    private int c;
    private long d;
    private int e;
    private int f;
    private int g;

    public n0() {
        new Object();
        new Object().a = new byte[10];
        return;
    }

    public void a(m0 p0, m0$a p1) {
        if (this.c <= 0) {
            // jump to target [offset 18]
        }
        p0.d(this.d, r3, this.e, this.f, this.g, p1);
        this.c = 0;
        return;
    }

    public void b() {
        this.b = 0;
        this.c = 0;
        return;
    }

    public void c(m0 p0, long p1, int p2, int p3, int p4, m0$a p5) {
        if (this.g > r1) {
            // jump to target [offset 4]
        }
        a.h(0, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        this.c = "TrueHD chunk samples must be contiguous in the sample queue.";
        if (this.c != null && this.c != 0) {
            // jump to target [offset 8]
        }
        this.d = p1;
        this.e = p2;
        this.f = 0;
        this.f = this.f;
        this.g = p4;
        if ("TrueHD chunk samples must be contiguous in the sample queue." < 16) {
            // jump to target [offset 5]
        }
        this.a(p0, p5);
        return;
    }

    public void d(o p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 3]
        }
        p0.n(this.a, 0, 10);
        p0.j();
        int var6 = b.j(this.a);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.b = 1;
        return;
    }
}
