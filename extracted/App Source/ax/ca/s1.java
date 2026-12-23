// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;
import java.util.List;

class s1 extends a {

    protected final String h;

    public s1(String p0, s2 p1, boolean p2, Date p3, boolean p4, List p5, boolean p6, String p7) {
        super(p0, p1, p2, p3, p4, p5, p6);
        if (p7 != null) {
            int var1 = p7.length();
            if (var1 >= 64) {
                int var2 = p7.length();
                if (var2 <= 64) {
                } else {
                    g.l("String 'contentHash' is longer than 64");
                    throw 0;
                    g.l("String 'contentHash' is shorter than 64");
                    throw 0;
                }
            }
        }
        this.h = p7;
        return;
    }

    public static s1$a c(String p0) {
        s1$a var1 = new s1$a(p0);
        return var1;
    }

    public String b() {
        String var1 = s1$b.b.j(this, true);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        Class var1 = p0.getClass();
        Class var2 = this.getClass();
        boolean var3 = var1.equals(var2);
        if (var3) {
            if (this.a != p0.a) {
                boolean var4 = this.a.equals(p0.a);
                if (!var4) { break; }
            }
            if (this.b != p0.b) {
                boolean var5 = this.b.equals(p0.b);
                if (!var5) { break; }
            }
            if (this.c == p0.c) {
                if (this.d != p0.d) {
                    if (this.d == null) { break; }
                    boolean var6 = this.d.equals(p0.d);
                    if (!var6) { break; }
                }
                if (this.e == p0.e) {
                    if (this.f != p0.f) {
                        if (this.f == null) { break; }
                        boolean var7 = this.f.equals(p0.f);
                        if (!var7) { break; }
                    }
                    if (this.g == p0.g) {
                        if (this.h != p0.h) {
                            if (this.h == null) { break; }
                            boolean var8 = this.h.equals(p0.h);
                            if (!var8) { break; }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        new Object[1][0] = this.h;
        int var1 = Arrays.hashCode(new Object[1]);
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = s1$b.b.j(this, false);
        return var1;
    }
}
