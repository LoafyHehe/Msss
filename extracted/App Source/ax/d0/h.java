// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class h implements Comparable {

    public int X;
    public int Y;
    public int Z;
    public float n0;
    public boolean o0;
    public final float[] p0;
    public boolean q;
    public final float[] q0;
    public h$a r0;
    public b[] s0;
    public int t0;
    public int u0;

    public h(h$a p0) {
        super();
        this.X = -1;
        this.Y = -1;
        this.Z = 0;
        this.o0 = 0;
        this.p0 = new float[9];
        this.q0 = new float[9];
        this.s0 = new b[16];
        this.t0 = 0;
        this.u0 = 0;
        this.r0 = p0;
        return;
    }

    public final void c(b p0) {
        if (0 >= this.t0) {
            // jump to target [offset 10]
        }
        if (this.s0[0] != p0) {
            // jump to target [offset 3]
        }
        return;
        if (this.s0[0] < 0) {
            // jump to target [offset 14]
        }
        Object[] var11 = Arrays.copyOf(this.s0, 0);
        this.s0 = var11;
        var11[this.t0] = p0;
        this.t0 = this.t0;
        return;
    }

    public final int compareTo(Object p0) {
        return this.X;
    }

    public final void f(b p0) {
        if (0 >= this.t0) {
            // jump to target [offset 32]
        }
        if (this.s0[0] != p0) {
            // jump to target [offset 23]
        }
        if (0 >= p0) {
            // jump to target [offset 12]
        }
        this.s0[0] = this.s0[this.s0[0]];
        this.t0 = this.t0;
        return;
        return;
    }

    public final void g() {
        this.r0 = h$a.Z;
        this.Z = 0;
        this.X = -1;
        this.Y = -1;
        this.n0 = 0;
        this.o0 = 0;
        if (0 >= this.t0) {
            // jump to target [offset 10]
        }
        this.s0[0] = 0;
        this.t0 = 0;
        this.u0 = 0;
        this.q = 0;
        Arrays.fill(this.q0, 0);
        return;
    }

    public final void h(d p0, float p1) {
        this.n0 = p1;
        this.o0 = 1;
        this.Y = -1;
        if (0 >= this.t0) {
            // jump to target [offset 12]
        }
        this.s0[0].h(p0, this, 0);
        this.t0 = 0;
        return;
    }

    public final void i(d p0, b p1) {
        if (0 >= this.t0) {
            // jump to target [offset 12]
        }
        this.s0[0].i(p0, p1, 0);
        this.t0 = 0;
        return;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("");
        StringBuilder var2 = var1.append(this.X);
        String var3 = var1.toString();
        return var3;
    }
}
