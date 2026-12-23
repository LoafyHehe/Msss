// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class f extends b {

    public h[] f;
    public h[] g;
    public int h;
    public f$b i;

    public final h a(boolean[] p0) {
        if (0 >= this.h) {
            // jump to target [offset 72]
        }
        if (p0[this.f[0].X] == null || p0[this.f[0].X] == 0) {
            // jump to target [offset 3]
        }
        this.i.a = this.f[0];
        if (-1 != -1) {
            // jump to target [offset 24]
        }
        if (8 < 0) {
            // jump to target [offset 48]
        }
        if (r7 <= 0) {
            // jump to target [offset 3]
        }
        if (this.i.a.q0[8] >= 0) {
            // jump to target [offset 3]
        }
        if (8 < 0) {
            // jump to target [offset 24]
        }
        if (r8 != null && r8 != 0) {
            // jump to target [offset 5]
        }
        if (this.i.a.q0[8][-1] >= 0) {
            // jump to target [offset 3]
        }
        if (0 != -1) {
            // jump to target [offset 4]
        }
        return 0;
        return this.f[0];
    }

    public final boolean e() {
        if (this.h != null && this.h != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void i(d p0, b p1, boolean p2) {
        if (p1.a != null && p1.a != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = p1.d.b();
        if (0 >= var5) {
            // jump to target [offset 122]
        }
        h var9 = p1.d.c(0);
        float var10 = p1.d.f(0);
        this.i.a = var9;
        if (var9.q == null || var9.q == 0) {
            // jump to target [offset 49]
        }
        if (0 >= 9) {
            // jump to target [offset 35]
        }
        this.i.a.q0[0] = p1.a.q0[0];
        float var19 = Math.abs(p1.a.q0[0]);
        if (var19 >= 0) {
            // jump to target [offset 9]
        }
        this.i.a.q0[0] = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 49]
        }
        this.i.b.k(this.i.a);
        if (0 >= 9) {
            // jump to target [offset 35]
        }
        if (this.i.a.q0[0] == null || this.i.a.q0[0] == 0) {
            // jump to target [offset 20]
        }
        float var34 = Math.abs(p1.a.q0[0]);
        if (var34 >= 0) {
            // jump to target [offset 3]
        }
        this.i.a.a.q0[0] = 0;
        this.i.a.a.q0[0] = 0;
        this.j(this.i.b);
        this.b = p1.b;
        this.k(p1.a);
        return;
    }

    public final void j(h p0) {
        if (this.h <= r3) {
            // jump to target [offset 24]
        }
        Object[] var4 = Arrays.copyOf(this.f, this.h);
        this.f = var4;
        Object[] var6 = Arrays.copyOf(var4, this.f);
        this.g = var6;
        this.f[this.h] = p0;
        this.h = r3;
        if (r3 <= 1) {
            // jump to target [offset 50]
        }
        if (this.f[this.h].X <= p0.X) {
            // jump to target [offset 42]
        }
        if (0 >= this.h) {
            // jump to target [offset 11]
        }
        this.g[0] = this.f[0];
        Object var20 = new Object();
        Arrays.sort(this.g, 0, this.f[0], var20);
        if (0 >= this.h) {
            // jump to target [offset 13]
        }
        this.f[0] = this.g[0];
        p0.q = 1;
        p0.c(this);
        return;
    }

    public final void k(h p0) {
        if (0 >= this.h) {
            // jump to target [offset 34]
        }
        if (this.f[0] != p0) {
            // jump to target [offset 25]
        }
        if (0 >= r3) {
            // jump to target [offset 12]
        }
        this.f[0] = this.f[r3];
        this.h = this.f;
        p0.q = 0;
        return;
        return;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder(" goal -> (");
        StringBuilder var2 = var1.append(this.b);
        StringBuilder var3 = var1.append(") : ");
        String var4 = var1.toString();
        if (0 >= this.h) {
            // jump to target [offset 28]
        }
        this.i.a = this.f[0];
        StringBuilder var9 = new StringBuilder(var4);
        StringBuilder var10 = var9.append(this.i);
        StringBuilder var11 = var9.append(" ");
        String var12 = var9.toString();
        return var12;
    }
}
