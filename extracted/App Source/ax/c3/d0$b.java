// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.d0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

public final class d0$b {

    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public d0$b(Object p0) {
        this(p0, -1L, r1);
        return;
    }

    public d0$b(Object p0, int p1, int p2, long p3) {
        this(p0, p1, p2, p3, r5, -1);
        return;
    }

    private d0$b(Object p0, int p1, int p2, long p3, int p4) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        return;
    }

    public d0$b(Object p0, long p1) {
        this(p0, -1, -1, p1, r5, -1);
        return;
    }

    public d0$b(Object p0, long p1, int p2) {
        this(p0, -1, -1, p1, r5, p2);
        return;
    }

    public d0$b a(Object p0) {
        boolean var1 = this.a.equals(p0);
        if (var1) {
            return this;
        }
        d0$b var2 = new d0$b(p0, this.b, this.c, this.d, r6, this.e);
        return var2;
    }

    public boolean b() {
        if (this.b != -1) {
            return true;
        }
        return false;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof d0$b)) {
            return false;
        }
        boolean var1 = this.a.equals(p0.a);
        if (var1) {
            if (this.b == p0.b) {
                if (this.c == p0.c) {
                    if (this.c == 0) {
                        if (this.e == p0.e) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        return (((((((((var1 + var1) * (var1 + var1)) + this.b) * (((var1 + var1) * (var1 + var1)) + this.b)) + this.c) * (((((var1 + var1) * (var1 + var1)) + this.b) * (((var1 + var1) * (var1 + var1)) + this.b)) + this.c)) + r2) * (((((((var1 + var1) * (var1 + var1)) + this.b) * (((var1 + var1) * (var1 + var1)) + this.b)) + this.c) * (((((var1 + var1) * (var1 + var1)) + this.b) * (((var1 + var1) * (var1 + var1)) + this.b)) + this.c)) + r2)) + this.e);
    }
}
