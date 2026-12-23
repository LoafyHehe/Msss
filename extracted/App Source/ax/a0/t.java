// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a0.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a0;

public final class t implements Cloneable {

    public int[] X;
    public Object[] Y;
    public int Z;
    public boolean q;

    public t() {
        super();
        if (4 >= 32) {
            // jump to target [offset 13]
        }
        if (40 > 1) {
            // jump to target [offset 4]
        }
        this.X = new int[1];
        this.Y = new Object[1];
        return;
    }

    public final void a(int p0, Object p1) {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 14]
        }
        if (p0 > this.X[r2]) {
            // jump to target [offset 6]
        }
        this.c(p0, p1);
        return;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 10]
        }
        if (this.Z < this.X) {
            // jump to target [offset 5]
        }
        u.b(this);
        if (this.Z < this.X) {
            // jump to target [offset 40]
        }
        if (4 >= 32) {
            // jump to target [offset 13]
        }
        if (this.X > 32) {
            // jump to target [offset 4]
        }
        int[] var25 = Arrays.copyOf(this.X, 32);
        this.X = var25;
        Object[] var27 = Arrays.copyOf(this.Y, 32);
        this.Y = var27;
        this.X[this.Z] = p0;
        this.Y[this.Z] = p1;
        this.Z = this.Z;
        return;
    }

    public final t b() {
        Object var1 = super.clone();
        Class var2 = var1.getClass();
        Object var3 = this.X.clone();
        var1.X = var3;
        Object var5 = this.Y.clone();
        var1.Y = var5;
        return var1;
    }

    public final void c(int p0, Object p1) {
        int var1 = a.a(this.Z, p0, this.X);
        if (var1 < 0) {
            // jump to target [offset 7]
        }
        this.Y[var1] = p1;
        return;
        if (var1 >= this.Z) {
            // jump to target [offset 17]
        }
        if (this.Y[var1] != u.a) {
            // jump to target [offset 9]
        }
        this.X[var1] = this.Y;
        this.Y[var1] = p1;
        return;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 19]
        }
        if (this.X < this.X) {
            // jump to target [offset 14]
        }
        u.b(this);
        int var23 = a.a(this.Z, this.Y, this.X);
        if (this.Z < this.X) {
            // jump to target [offset 39]
        }
        if (4 >= 32) {
            // jump to target [offset 13]
        }
        if (this.Z > 32) {
            // jump to target [offset 4]
        }
        int[] var33 = Arrays.copyOf(this.X, 32);
        this.X = var33;
        Object[] var35 = Arrays.copyOf(this.Y, 32);
        this.Y = var35;
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 16]
        }
        o0.b(4, var23, this.Z, this.X, this.X);
        o0.d(this.Y, 4, this.Y, var23, this.Z);
        this.X[var23] = this.Y;
        this.Y[var23] = p1;
        this.Z = this.Z;
        return;
    }

    public final Object clone() {
        t var1 = this.b();
        return var1;
    }

    public final int d() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 5]
        }
        u.b(this);
        return this.Z;
    }

    public final Object e(int p0) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 5]
        }
        u.b(this);
        if (p0 >= r1) {
            // jump to target [offset 5]
        }
        return this.Y[p0];
        ArrayIndexOutOfBoundsException var9 = new ArrayIndexOutOfBoundsException();
        throw var9;
    }

    public final String toString() {
        int var1 = this.d();
        if (var1 > 0) {
            // jump to target [offset 5]
        }
        return "{}";
        StringBuilder var6 = new StringBuilder(this.Z);
        StringBuilder var7 = var6.append(123);
        if (0 >= this.Z) {
            // jump to target [offset 46]
        }
        if (0 <= 0) {
            // jump to target [offset 7]
        }
        StringBuilder var14 = var6.append(", ");
        if (this.q == null || this.q == 0) {
            // jump to target [offset 5]
        }
        u.b(this);
        StringBuilder var19 = var6.append(this.X[0]);
        StringBuilder var20 = var6.append(61);
        Object var21 = this.e(0);
        if (var21 == this) {
            // jump to target [offset 6]
        }
        StringBuilder var25 = var6.append(var21);
        StringBuilder var26 = var6.append("(this Map)");
        StringBuilder var27 = var6.append(125);
        String var28 = var6.toString();
        return var28;
    }
}
