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
        s2 var3 = new s2();
        s2 var4 = var3.d(s2$c.X);
        s2.d = var4;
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
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 >= 9) {
                boolean var2 = Pattern.matches("[0-9a-f]+", p0);
                if (var2) {
                    s2 var3 = new s2();
                    s2 var4 = var3.e(s2$c.Y, p0);
                    return var4;
                }
                g.l("String does not match pattern");
                return null;
            }
            g.l("String is shorter than 9");
            return null;
        }
        g.l("Value is null");
        return null;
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
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof s2)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (s2$a.a[var1] != 1) {
                if (s2$a.a[var1] != 2) {
                    if (s2$a.a[var1] != 3) {
                        return false;
                    }
                    if (this.b != p0.b) {
                        boolean var2 = this.b.equals(p0.b);
                        if (var2) {
                        } else {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = s2$b.b.j(this, false);
        return var1;
    }
}
