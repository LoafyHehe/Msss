// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class i implements Cloneable {

    public long[] X;
    public Object[] Y;
    public int Z;
    public boolean q;

    public i() {
        new Object();
        if (4 >= 32) {
            // jump to target [offset 13]
        }
        if (80 > 1) {
            // jump to target [offset 4]
        }
        new Object().X = new long[1];
        new Object().Y = new Object[1];
        return;
    }

    public final void a(long p0, Long p1) {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 16]
        }
        if (this.X > 0) {
            // jump to target [offset 6]
        }
        this.g(p0, r11, p1);
        return;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 41]
        }
        if (this.Z < this.X[idx]) {
            // jump to target [offset 36]
        }
        if (0 >= this.Z) {
            // jump to target [offset 24]
        }
        if (this.Y[idx] == j.a) {
            // jump to target [offset 15]
        }
        if (0 == 0) {
            // jump to target [offset 11]
        }
        array[idx] = this.X[idx];
        array[idx] = this.Y[idx];
        array[idx] = 0;
        this.q = 0;
        this.Z = 0;
        if (0 < this.X) {
            // jump to target [offset 40]
        }
        if (4 >= 32) {
            // jump to target [offset 13]
        }
        if (this.X > 32) {
            // jump to target [offset 4]
        }
        long[] var38 = Arrays.copyOf(this.X, 32);
        this.X = var38;
        Object[] var40 = Arrays.copyOf(this.Y, 32);
        this.Y = var40;
        array[idx] = p0;
        array[idx] = p1;
        this.Z = 0;
        return;
    }

    public final void b() {
        if (0 >= this.Z) {
            // jump to target [offset 8]
        }
        array[idx] = 0;
        this.Z = 0;
        this.q = 0;
        return;
    }

    public final i c() {
        Object var1 = super.clone();
        Class var2 = var1.getClass();
        Object var3 = this.X.clone();
        var1.X = var3;
        Object var5 = this.Y.clone();
        var1.Y = var5;
        return var1;
    }

    public final Object clone() {
        i var1 = this.c();
        return var1;
    }

    public final Object d(long p0) {
        int var1 = a.b(p0, r4, this.X, this.Z);
        if (var1 < 0) {
            // jump to target [offset 12]
        }
        if (this.Y[idx] != j.a) {
            // jump to target [offset 3]
        }
        return this.Y[idx];
        return 0;
    }

    public final Object e(long p0) {
        Long var1 = Long.valueOf(-1L, r1);
        int var2 = a.b(p0, r5, this.X, this.Z);
        if (var2 < 0) {
            // jump to target [offset 12]
        }
        if (this.Y[idx] != j.a) {
            // jump to target [offset 3]
        }
        return this.Y[idx];
        return var1;
    }

    public final long f(int p0) {
        if (p0 < 0) {
            // jump to target [offset 50]
        }
        if (p0 >= this.Z) {
            // jump to target [offset 46]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 37]
        }
        if (0 >= this.Z) {
            // jump to target [offset 24]
        }
        if (this.Y[idx] == j.a) {
            // jump to target [offset 15]
        }
        if (0 == 0) {
            // jump to target [offset 11]
        }
        array[idx] = this.X[idx];
        array[idx] = this.Y[idx];
        array[idx] = 0;
        this.q = 0;
        this.Z = 0;
        return this.X[idx];
        String var25 = d.c(p0, "Expected index to be within 0..size()-1, but was ");
        g.l(var25);
        return 0L;
    }

    public final void g(long p0, Object p1) {
        int var1 = a.b(p0, r12, this.X, this.Z);
        if (var1 < 0) {
            // jump to target [offset 7]
        }
        array[idx] = p1;
        return;
        if (var1 >= this.Z) {
            // jump to target [offset 15]
        }
        if (this.Y[idx] != j.a) {
            // jump to target [offset 9]
        }
        array[idx] = this.Y;
        array[idx] = p1;
        return;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 45]
        }
        if (this.X < this.Y[idx]) {
            // jump to target [offset 40]
        }
        if (0 >= this.X) {
            // jump to target [offset 22]
        }
        if (this.Y[idx] == j.a) {
            // jump to target [offset 15]
        }
        if (0 == 0) {
            // jump to target [offset 11]
        }
        array[idx] = this.X[idx];
        array[idx] = this.Y[idx];
        array[idx] = 0;
        this.q = 0;
        this.Z = 0;
        int var36 = a.b(this.Y, r12, this.X, 0);
        if (this.Z < this.X) {
            // jump to target [offset 39]
        }
        if (4 >= 32) {
            // jump to target [offset 13]
        }
        if (this.Z > 32) {
            // jump to target [offset 4]
        }
        long[] var46 = Arrays.copyOf(this.X, 32);
        this.X = var46;
        Object[] var48 = Arrays.copyOf(this.Y, 32);
        this.Y = var48;
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 19]
        }
        Class var53 = this.X.getClass();
        System.arraycopy(this.X, var36, this.X, 32, this.Z);
        o0.d(this.Y, 32, this.Y, var36, this.Z);
        array[idx] = this.Y;
        array[idx] = p1;
        this.Z = this.Z;
        return;
    }

    public final int h() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 39]
        }
        if (0 >= this.Z) {
            // jump to target [offset 24]
        }
        if (this.Y[idx] == j.a) {
            // jump to target [offset 15]
        }
        if (0 == 0) {
            // jump to target [offset 11]
        }
        array[idx] = this.X[idx];
        array[idx] = this.Y[idx];
        array[idx] = 0;
        this.q = 0;
        this.Z = 0;
        return this.Z;
    }

    public final Object i(int p0) {
        if (p0 < 0) {
            // jump to target [offset 49]
        }
        if (p0 >= this.Z) {
            // jump to target [offset 45]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 36]
        }
        if (0 >= this.Z) {
            // jump to target [offset 23]
        }
        if (this.Y[idx] == j.a) {
            // jump to target [offset 14]
        }
        if (0 == 0) {
            // jump to target [offset 10]
        }
        array[idx] = this.X[idx];
        array[idx] = this.Y[idx];
        array[idx] = 0;
        this.q = 0;
        this.Z = 0;
        return this.Y[idx];
        String var25 = d.c(this.Y[idx], "Expected index to be within 0..size()-1, but was ");
        g.l(var25);
        return this.Y;
    }

    public final String toString() {
        int var1 = this.h();
        if (var1 > 0) {
            // jump to target [offset 5]
        }
        return "{}";
        new StringBuilder(this.Z);
        StringBuilder var7 = new StringBuilder(this.Z).append(123);
        if (0 >= this.Z) {
            // jump to target [offset 39]
        }
        if (0 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var14 = new StringBuilder(this.Z).append(", ");
        long var15 = this.f(0);
        StringBuilder var16 = new StringBuilder(this.Z).append(var15, r4);
        StringBuilder var17 = new StringBuilder(this.Z).append(61);
        Object var18 = this.i(0);
        if (var18 == new StringBuilder(this.Z)) {
            // jump to target [offset 6]
        }
        StringBuilder var22 = new StringBuilder(this.Z).append(var18);
        StringBuilder var23 = new StringBuilder(this.Z).append("(this Map)");
        StringBuilder var24 = new StringBuilder(this.Z).append(125);
        String var25 = new StringBuilder(this.Z).toString();
        return var25;
    }
}
