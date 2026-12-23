// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public final class f {

    public static final f c;
    public static final f d;
    private f$c a;
    private String b;

    static {
        f var1 = new f();
        f var2 = var1.d(f$c.X);
        f.c = var2;
        f var4 = new f();
        f var5 = var4.d(f$c.Y);
        f.d = var5;
        return;
    }

    private f() {
        super();
        return;
    }

    public static String a(f p0) {
        return p0.b;
    }

    public static f c(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 41]
        }
        int var4 = p0.length();
        if (var4 < 1) {
            // jump to target [offset 28]
        }
        boolean var8 = Pattern.matches("(/|ptid:).*", p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        f var12 = new f();
        f var13 = var12.e(f$c.q, p0);
        return var13;
        g.l("String does not match pattern");
        return var12;
        g.l("String is shorter than 1");
        return var12;
        g.l("Value is null");
        return var12;
    }

    private f d(f$c p0) {
        f var1 = new f();
        var1.a = p0;
        return var1;
    }

    private f e(f$c p0, String p1) {
        f var1 = new f();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public f$c b() {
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
        if ((p0 instanceof f) == null || (p0 instanceof f) == 0) {
            // jump to target [offset 44]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (f$a.a[var16] == 1) {
            // jump to target [offset 10]
        }
        if (f$a.a[var16] == 2) {
            // jump to target [offset 6]
        }
        if (f$a.a[var16] == 3) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        if (this.b == 3.b) {
            // jump to target [offset 10]
        }
        boolean var31 = this.b.equals(3.b);
        if (var31 == null || var31 == 0) {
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
        String var1 = f$b.b.j(this, 0);
        return var1;
    }
}
