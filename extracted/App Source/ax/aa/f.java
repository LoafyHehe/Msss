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
        new f();
        f var2 = new f().d(f$c.X);
        f.c = var2;
        new f();
        f var5 = new f().d(f$c.Y);
        f.d = var5;
        return;
    }

    private f() {
        new Object();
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
        new f();
        f var13 = new f().e(f$c.q, p0);
        return var13;
        g.l("String does not match pattern");
        return new f();
        g.l("String is shorter than 1");
        return new f();
        g.l("Value is null");
        return new f();
    }

    private f d(f$c p0) {
        new f();
        new f().a = p0;
        return new f();
    }

    private f e(f$c p0, String p1) {
        new f();
        new f().a = p0;
        new f().b = p1;
        return new f();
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
        if (f$a.a[idx] == 1) {
            // jump to target [offset 10]
        }
        if (f$a.a[idx] == 2) {
            // jump to target [offset 6]
        }
        if (f$a.a[idx] == 3) {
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
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = f$b.b.j(this, 0);
        return var1;
    }
}
