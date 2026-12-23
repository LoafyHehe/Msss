// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import java.util.List;

public final class g {

    public static final g c;
    private g$c a;
    private List b;

    static {
        g var1 = new g();
        g var2 = var1.d(g$c.X);
        g.c = var2;
        return;
    }

    private g() {
        super();
        return;
    }

    public static List a(g p0) {
        return p0.b;
    }

    public static g b(List p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 78]
        }
        int var4 = p0.size();
        if (var4 < 1) {
            // jump to target [offset 65]
        }
        Iterator var8 = p0.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 43]
        }
        Object var13 = var8.next();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 29]
        }
        int var17 = var13.length();
        if (var17 < 1) {
            // jump to target [offset 17]
        }
        boolean var21 = Pattern.matches("(/|ptid:).*", var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        g.l("Stringan item in list does not match pattern");
        return 0;
        g.l("Stringan item in list is shorter than 1");
        return 0;
        g.l("An item in list is null");
        return 0;
        g var31 = new g();
        g var32 = var31.e(g$c.q, "An item in list is null");
        return var32;
        g.l("List has fewer than 1 items");
        return var31;
        g.l("Value is null");
        return var31;
    }

    private g d(g$c p0) {
        g var1 = new g();
        var1.a = p0;
        return var1;
    }

    private g e(g$c p0, List p1) {
        g var1 = new g();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public g$c c() {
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
        if ((p0 instanceof g) == null || (p0 instanceof g) == 0) {
            // jump to target [offset 41]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (g$a.a[var16] == 1) {
            // jump to target [offset 7]
        }
        if (g$a.a[var16] == 2) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == 2.b) {
            // jump to target [offset 10]
        }
        boolean var28 = this.b.equals(2.b);
        if (var28 == null || var28 == 0) {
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
        String var1 = g$b.b.j(this, 0);
        return var1;
    }
}
