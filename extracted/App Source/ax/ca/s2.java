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
        new s2();
        s2 var2 = new s2().d(s2$c.q);
        s2.c = var2;
        new s2();
        s2 var5 = new s2().d(s2$c.X);
        s2.d = var5;
        return;
    }

    private s2() {
        new Object();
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
        new s2();
        s2 var13 = new s2().e(s2$c.Y, p0);
        return var13;
        g.l("String does not match pattern");
        return new s2();
        g.l("String is shorter than 9");
        return new s2();
        g.l("Value is null");
        return new s2();
    }

    private s2 d(s2$c p0) {
        new s2();
        new s2().a = p0;
        return new s2();
    }

    private s2 e(s2$c p0, String p1) {
        new s2();
        new s2().a = p0;
        new s2().b = p1;
        return new s2();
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
        if (s2$a.a[idx] == 1) {
            // jump to target [offset 23]
        }
        if (s2$a.a[idx] == 2) {
            // jump to target [offset 20]
        }
        if (s2$a.a[idx] == 3) {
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
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = s2$b.b.j(this, 0);
        return var1;
    }
}
