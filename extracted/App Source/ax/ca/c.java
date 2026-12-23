// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class c {

    private c$c a;
    private r2 b;

    private c() {
        super();
        return;
    }

    public static r2 a(c p0) {
        return p0.b;
    }

    public static c b(r2 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        c var4 = new c();
        c var5 = var4.d(c$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private c d(c$c p0, r2 p1) {
        c var1 = new c();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public c$c c() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ((p0 instanceof c) == null || (p0 instanceof c) == 0) {
            // jump to target [offset 37]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (c$a.a[var16] == 1) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var24 = this.b.equals(p0.b);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = c$b.b.j(this, 0);
        return var1;
    }
}
