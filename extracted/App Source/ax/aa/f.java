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
        f var3 = new f();
        f var4 = var3.d(f$c.Y);
        f.d = var4;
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
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 >= 1) {
                boolean var2 = Pattern.matches("(/|ptid:).*", p0);
                if (var2) {
                    f var3 = new f();
                    f var4 = var3.e(f$c.q, p0);
                    return var4;
                }
                g.l("String does not match pattern");
                return null;
            }
            g.l("String is shorter than 1");
            return null;
        }
        g.l("Value is null");
        return null;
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
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof f)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            if (f$a.a[var1] != 1) {
                if (f$a.a[var1] != 2) {
                    if (f$a.a[var1] != 3) {
                        return false;
                    }
                }
                return true;
            }
            if (this.b != p0.b) {
                boolean var2 = this.b.equals(p0.b);
                if (var2) {
                } else {
                    return false;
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
        String var1 = f$b.b.j(this, false);
        return var1;
    }
}
