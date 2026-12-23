// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class a implements b$a {

    public int a;
    public final b b;
    public final c c;
    public int d;
    public int[] e;
    public int[] f;
    public float[] g;
    public int h;
    public int i;
    public boolean j;

    public a(b p0, c p1) {
        super();
        this.a = 0;
        this.d = 8;
        this.e = new int[8];
        this.f = new int[8];
        this.g = new float[8];
        this.h = -1;
        this.i = -1;
        this.j = 0;
        this.b = p0;
        this.c = p1;
        return;
    }

    public final void a(h p0, float p1) {
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        float var4 = this.j(p0, 1);
        return;
        if (this.h != -1) {
            // jump to target [offset 52]
        }
        this.h = 0;
        this.g[0] = p1;
        this.e[0] = p0.X;
        this.f[0] = -1;
        p0.u0 = p0.u0;
        p0.c(this.b);
        this.a = this.a;
        if (this.j != null && this.j != 0) {
            // jump to target [offset 206]
        }
        this.i = this.i;
        if (this.i < p0.X) {
            // jump to target [offset 196]
        }
        this.j = 1;
        this.i = this.i;
        return;
        if (p0.X == -1) {
            // jump to target [offset 29]
        }
        if (0 >= this.a) {
            // jump to target [offset 25]
        }
        if (this.e[p0.X] != this.i.X) {
            // jump to target [offset 7]
        }
        this.g[p0.X] = this.e;
        return;
        if (this.e[p0.X] >= this.i.X) {
            // jump to target [offset 3]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 11]
        }
        if (this.e[this.i] != -1) {
            // jump to target [offset 3]
        }
        if (this.e < this.e[this.i]) {
            // jump to target [offset 23]
        }
        if (this.a >= this.i.X) {
            // jump to target [offset 18]
        }
        if (0 >= this.i.X) {
            // jump to target [offset 11]
        }
        if (this.e[0] != -1) {
            // jump to target [offset 4]
        }
        if (0 < this.e) {
            // jump to target [offset 43]
        }
        this.d = this.d;
        this.j = 0;
        this.i = 0;
        float[] var64 = Arrays.copyOf(this.g, this.d);
        this.g = var64;
        int[] var66 = Arrays.copyOf(this.e, this.d);
        this.e = var66;
        int[] var68 = Arrays.copyOf(this.f, this.d);
        this.f = var68;
        this.e[0] = this.g.X;
        this.g[0] = this.e;
        if (p0.X == -1) {
            // jump to target [offset 9]
        }
        this.f[0] = this.f[p0.X];
        this.f[p0.X] = 0;
        this.f[0] = this.h;
        this.h = 0;
        this.g.u0 = this.g.u0;
        this.g.c(this.b);
        this.a = this.a;
        if (this.j != null && this.j != 0) {
            // jump to target [offset 7]
        }
        this.i = this.i;
        if (this.a < 0) {
            // jump to target [offset 4]
        }
        this.j = 1;
        if (this.i < 0) {
            // jump to target [offset 8]
        }
        this.j = 1;
        this.i = this.i;
        return;
    }

    public final int b() {
        return this.a;
    }

    public final h c(int p0) {
        if (this.h == -1) {
            // jump to target [offset 28]
        }
        if (0 >= this.a) {
            // jump to target [offset 24]
        }
        if (0 != p0) {
            // jump to target [offset 15]
        }
        return this.c.c[this.e[this.h]];
        return 0;
    }

    public final void clear() {
        if (this.h == -1) {
            // jump to target [offset 32]
        }
        if (0 >= this.a) {
            // jump to target [offset 28]
        }
        if (this.c.c[this.e[this.h]] == null || this.c.c[this.e[this.h]] == 0) {
            // jump to target [offset 7]
        }
        this.c.c[this.e[this.h]].f(this.b);
        this.h = this.f;
        this.i = this.f;
        this.j = 0;
        this.a = 0;
        return;
    }

    public final boolean d(h p0) {
        if (this.h != -1) {
            // jump to target [offset 3]
        }
        if (this.h == -1) {
            // jump to target [offset 23]
        }
        if (0 >= this.a) {
            // jump to target [offset 19]
        }
        if (this.e[this.h] != p0.X) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void e() {
        if (this.h == -1) {
            // jump to target [offset 23]
        }
        if (0 >= this.a) {
            // jump to target [offset 19]
        }
        this.g[this.h] = this.g[this.h];
        return;
    }

    public final float f(int p0) {
        if (this.h == -1) {
            // jump to target [offset 20]
        }
        if (0 >= this.a) {
            // jump to target [offset 16]
        }
        if (0 != p0) {
            // jump to target [offset 7]
        }
        return this.g[this.h];
        return 0;
    }

    public final float g(h p0) {
        if (this.h == -1) {
            // jump to target [offset 26]
        }
        if (0 >= this.a) {
            // jump to target [offset 22]
        }
        if (this.e[this.h] != p0.X) {
            // jump to target [offset 7]
        }
        return this.g[this.h];
        return 0;
    }

    public final void h(h p0, float p1, boolean p2) {
        if (r2 <= 0) {
            // jump to target [offset 8]
        }
        if (r2 >= 0) {
            // jump to target [offset 4]
        }
        if (this.h != -1) {
            // jump to target [offset 52]
        }
        this.h = 0;
        this.g[0] = p1;
        this.e[0] = p0.X;
        this.f[0] = -1;
        p0.u0 = p0.u0;
        p0.c(this.b);
        this.a = this.a;
        if (this.j != null && this.j != 0) {
            // jump to target [offset 254]
        }
        this.i = this.i;
        if (this.i < p0.X) {
            // jump to target [offset 244]
        }
        this.j = 1;
        this.i = this.i;
        return;
        if (this.h == -1) {
            // jump to target [offset 82]
        }
        if (0 >= this.a) {
            // jump to target [offset 78]
        }
        if (this.e[this.h] != this.i.X) {
            // jump to target [offset 60]
        }
        if (-1165815185 <= 0) {
            // jump to target [offset 7]
        }
        if (981668463 >= 0) {
            // jump to target [offset 3]
        }
        this.g[this.h] = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 200]
        }
        if (this.h != this.h) {
            // jump to target [offset 7]
        }
        this.h = this.f[this.h];
        this.f[-1] = this.f[this.h];
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 5]
        }
        this.i.f(this.b);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 4]
        }
        this.i = this.h;
        this.i.u0 = this.i.u0;
        this.a = this.a;
        return;
        if (this.e[this.h] >= this.i.X) {
            // jump to target [offset 3]
        }
        if (this.j == null || this.j == 0) {
            // jump to target [offset 11]
        }
        if (this.e[this.i] != 0) {
            // jump to target [offset 3]
        }
        if (this.e < this.e[this.i]) {
            // jump to target [offset 23]
        }
        if (this.a >= this.f[this.h]) {
            // jump to target [offset 18]
        }
        if (0 >= this.f[this.h]) {
            // jump to target [offset 11]
        }
        if (this.e[0] != 0) {
            // jump to target [offset 4]
        }
        if (0 < this.e) {
            // jump to target [offset 43]
        }
        this.d = this.d;
        this.j = this.g;
        this.i = this.e;
        float[] var89 = Arrays.copyOf(this.g, this.d);
        this.g = var89;
        int[] var91 = Arrays.copyOf(this.e, this.d);
        this.e = var91;
        int[] var93 = Arrays.copyOf(this.f, this.d);
        this.f = var93;
        this.e[0] = this.a.X;
        this.g[0] = this.i.u0;
        if (this.h == 0) {
            // jump to target [offset 9]
        }
        this.f[0] = this.f[this.h];
        this.f[this.h] = 0;
        this.f[0] = this.h;
        this.h = 0;
        this.a.u0 = this.a.u0;
        this.a.c(this.b);
        this.a = this.a;
        if (this.j != null && this.j != 0) {
            // jump to target [offset 7]
        }
        this.i = this.i;
        if (this.i < 0) {
            // jump to target [offset 8]
        }
        this.j = 1;
        this.i = this.i;
        return;
    }

    public final float i(b p0, boolean p1) {
        float var1 = this.g(p0.a);
        float var2 = this.j(p0.a, p1);
        int var3 = p0.d.b();
        if (0 >= var3) {
            // jump to target [offset 18]
        }
        h var7 = p0.d.c(0);
        float var8 = p0.d.g(var7);
        this.h(var7, var8, p1);
        return var1;
    }

    public final float j(h p0, boolean p1) {
        if (this.h != -1) {
            // jump to target [offset 3]
        }
        if (this.h == -1) {
            // jump to target [offset 73]
        }
        if (0 >= this.a) {
            // jump to target [offset 69]
        }
        if (this.e[this.h] != p0.X) {
            // jump to target [offset 51]
        }
        if (this.h != this.h) {
            // jump to target [offset 7]
        }
        this.h = this.f[this.h];
        this.f[-1] = this.f[this.h];
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        p0.f(this.b);
        p0.u0 = p0.u0;
        this.a = this.a;
        this.e[this.h] = -1;
        if (this.j == null || this.j == 0) {
            // jump to target [offset 4]
        }
        this.i = this.h;
        return this.g[this.h];
        return 0;
    }

    public final void k(float p0) {
        if (this.h == -1) {
            // jump to target [offset 20]
        }
        if (0 >= this.a) {
            // jump to target [offset 16]
        }
        this.g[this.h] = this.g[this.h];
        return;
    }

    public final String toString() {
        if (this.h == -1) {
            // jump to target [offset 64]
        }
        if (0 >= this.a) {
            // jump to target [offset 60]
        }
        String var7 = "".concat(" -> ");
        StringBuilder var8 = new StringBuilder(var7);
        StringBuilder var9 = var8.append(this.g[this.h]);
        StringBuilder var10 = var8.append(" : ");
        String var11 = var8.toString();
        StringBuilder var12 = new StringBuilder(var11);
        StringBuilder var13 = var12.append(this.c.c[this.e[this.h]]);
        String var14 = var12.toString();
        return var14;
    }
}
