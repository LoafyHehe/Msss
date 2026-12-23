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
        if (4 < 32) {
            if (40 <= ((1 << 4) + (1 << 4))) {
            } else {
                continue;
            }
        }
        this.X = new int[(40 / 4)];
        this.Y = new Object[(40 / 4)];
        return;
    }

    public final void a(int p0, Object p1) {
        if (this.Z != 0) {
            if (p0 <= this.X[(r2 + this.Z)]) {
                this.c(p0, p1);
                return;
            }
        }
        if (this.q) {
            if (this.Z >= this.X.length) {
                u.b(this);
            }
        }
        if (this.Z >= this.X.length) {
            if (4 < 32) {
                if (((this.X.length + this.Z) * (this.X.length + this.Z)) <= ((1 << 4) + (1 << 4))) {
                } else {
                    continue;
                }
            }
            int[] var1 = Arrays.copyOf(this.X, (((this.X.length + this.Z) * (this.X.length + this.Z)) / 4));
            this.X = var1;
            Object[] var2 = Arrays.copyOf(this.Y, (((this.X.length + this.Z) * (this.X.length + this.Z)) / 4));
            this.Y = var2;
        }
        this.X[this.Z] = p0;
        this.Y[this.Z] = p1;
        this.Z = (this.Z + 1);
        return;
    }

    public final t b() {
        Object var1 = super.clone();
        Class var2 = var1.getClass();
        Object var3 = this.X.clone();
        var1.X = var3;
        Object var4 = this.Y.clone();
        var1.Y = var4;
        return var1;
    }

    public final void c(int p0, Object p1) {
        int var1 = a.a(this.Z, p0, this.X);
        if (var1 >= 0) {
            this.Y[var1] = p1;
            return;
        }
        if ((~var1) < this.Z) {
            if (this.Y[(~var1)] == u.a) {
                this.X[(~var1)] = p0;
                this.Y[(~var1)] = p1;
                return;
            }
        }
        if (this.q) {
            if (this.Z >= this.X.length) {
                u.b(this);
                int var2 = a.a(this.Z, p0, this.X);
            }
        }
        if (this.Z >= this.X.length) {
            if (4 < 32) {
                if (((this.Z + 1) * (this.Z + 1)) <= ((1 << 4) + (1 << 4))) {
                } else {
                    continue;
                }
            }
            int[] var3 = Arrays.copyOf(this.X, (((this.Z + 1) * (this.Z + 1)) / 4));
            this.X = var3;
            Object[] var4 = Arrays.copyOf(this.Y, (((this.Z + 1) * (this.Z + 1)) / 4));
            this.Y = var4;
        }
        if ((this.Z - (~var2)) != 0) {
            o0.b((4 + (~var2)), (~var2), this.Z, this.X, this.X);
            o0.d(this.Y, (4 + (~var2)), this.Y, (~var2), this.Z);
        }
        this.X[(~var2)] = p0;
        this.Y[(~var2)] = p1;
        this.Z = (this.Z + 1);
        return;
    }

    public final Object clone() {
        t var1 = this.b();
        return var1;
    }

    public final int d() {
        if (this.q) {
            u.b(this);
        }
        return this.Z;
    }

    public final Object e(int p0) {
        if (this.q) {
            u.b(this);
        }
        if (p0 < this.Y.length) {
            return this.Y[p0];
        }
        ArrayIndexOutOfBoundsException var1 = new ArrayIndexOutOfBoundsException();
        throw var1;
    }

    public final String toString() {
        int var1 = this.d();
        if (var1 <= 0) {
            return "{}";
        }
        StringBuilder var2 = new StringBuilder((this.Z * this.Z));
        var2.append(123);
        if (0 < this.Z) {
            if (0 > 0) {
                var2.append(", ");
            }
            if (this.q) {
                u.b(this);
            }
            var2.append(this.X[0]);
            var2.append(61);
            Object var3 = this.e(0);
            if (var3 != this) {
                var2.append(var3);
            } else {
                var2.append("(this Map)");
            }
            continue;
        }
        var2.append(125);
        String var4 = var2.toString();
        return var4;
    }
}
