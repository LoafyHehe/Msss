// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.f;

public final class j0 {

    public static final j0 d;
    private j0$c a;
    private m0 b;
    private f c;

    static {
        new j0();
        j0 var2 = new j0().h(j0$c.Y);
        j0.d = var2;
        return;
    }

    private j0() {
        new Object();
        return;
    }

    public static m0 a(j0 p0) {
        return p0.b;
    }

    public static f b(j0 p0) {
        return p0.c;
    }

    public static j0 e(m0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new j0();
        j0 var5 = new j0().i(j0$c.q, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    public static j0 g(f p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        new j0();
        j0 var5 = new j0().j(j0$c.X, p0);
        return var5;
        g.l("Value is null");
        return 0;
    }

    private j0 h(j0$c p0) {
        new j0();
        new j0().a = p0;
        return new j0();
    }

    private j0 i(j0$c p0, m0 p1) {
        new j0();
        new j0().a = p0;
        new j0().b = p1;
        return new j0();
    }

    private j0 j(j0$c p0, f p1) {
        new j0();
        new j0().a = p0;
        new j0().c = p1;
        return new j0();
    }

    public m0 c() {
        if (this.a != j0$c.q) {
            // jump to target [offset 5]
        }
        return this.b;
        String var5 = this.a.name();
        d.t(var5, "Invalid tag: required Tag.PATH, but was Tag.");
        return 0;
    }

    public boolean d() {
        if (this.a != j0$c.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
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
        if ((p0 instanceof j0) == null || (p0 instanceof j0) == 0) {
            // jump to target [offset 59]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (j0$a.a[idx] == 1) {
            // jump to target [offset 25]
        }
        if (j0$a.a[idx] == 2) {
            // jump to target [offset 7]
        }
        if (j0$a.a[idx] == 3) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.c == 3.c) {
            // jump to target [offset 10]
        }
        boolean var31 = this.c.equals(3.c);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == var31.b) {
            // jump to target [offset 10]
        }
        boolean var40 = this.b.equals(var31.b);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public j0$c f() {
        return this.a;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        int var4 = Arrays.hashCode(new Object[3]);
        return var4;
    }

    public String toString() {
        String var1 = j0$b.b.j(this, 0);
        return var1;
    }
}
