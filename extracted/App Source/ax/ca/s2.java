// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class s2 {

    public static final s2 c;
    public static final s2 d;
    private s2$c a;
    private String b;

    static {
        s2 var1 = new s2();
        s2 var2 = var1.d(s2$c.q);
        s2.c = var2;
        s2 var4 = new s2();
        s2 var5 = var4.d(s2$c.X);
        s2.d = var5;
        return;
    }

    private s2() {
        super();
        return;
    }

    public static String a(s2 p0) {
        return p0.b;
    }

    public static s2 c(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 42]
        }
        int var4 = p0.length();
        if (var4 < 9) {
            // jump to target [offset 28]
        }
        boolean var8 = Pattern.matches("[0-9a-f]+", p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        s2 var12 = new s2();
        s2 var13 = var12.e(s2$c.Y, p0);
        return var13;
        g.l("String does not match pattern");
        return var12;
        g.l("String is shorter than 9");
        return var12;
        g.l("Value is null");
        return var12;
    }

    private s2 d(s2$c p0) {
        s2 var1 = new s2();
        var1.a = p0;
        return var1;
    }

    private s2 e(s2$c p0, String p1) {
        s2 var1 = new s2();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public s2$c b() {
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
        if ((p0 instanceof s2) == null || (p0 instanceof s2) == 0) {
            // jump to target [offset 43]
        }
        if (this.a == p0.a) {
            // jump to target [offset 3]
        }
        return 0;
        int var16 = this.a.ordinal();
        if (s2$a.a[var16] == 1) {
            // jump to target [offset 23]
        }
        if (s2$a.a[var16] == 2) {
            // jump to target [offset 20]
        }
        if (s2$a.a[var16] == 3) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var30 = this.b.equals(p0.b);
        if (var30 == null || var30 == 0) {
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
        String var1 = s2$b.b.j(this, 0);
        return var1;
    }
}
