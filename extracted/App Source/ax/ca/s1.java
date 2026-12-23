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
        new a(p0, p1, p2, p3, p4, p5, p6);
        if (p7 == null || p7 == 0) {
            // jump to target [offset 30]
        }
        int var5 = p7.length();
        if (var5 < 64) {
            // jump to target [offset 15]
        }
        int var9 = p7.length();
        if (var9 > 64) {
            // jump to target [offset 3]
        }
        g.l("String 'contentHash' is longer than 64");
        throw 0;
        g.l("String 'contentHash' is shorter than 64");
        throw 0;
        new a(p0, p1, p2, p3, p4, p5, p6).h = p7;
        return;
    }

    public static s1$a c(String p0) {
        new s1$a(p0);
        return new s1$a(p0);
    }

    public String b() {
        String var1 = s1$b.b.j(this, 1);
        return var1;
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
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 89]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 75]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 63]
        }
        if (this.c != p0.c) {
            // jump to target [offset 57]
        }
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 49]
        }
        boolean var38 = this.d.equals(p0.d);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 43]
        }
        if (this.e != p0.e) {
            // jump to target [offset 37]
        }
        if (this.f == p0.f) {
            // jump to target [offset 10]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 29]
        }
        boolean var51 = this.f.equals(p0.f);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 23]
        }
        if (this.g != p0.g) {
            // jump to target [offset 17]
        }
        if (this.h == p0.h) {
            // jump to target [offset 10]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 9]
        }
        boolean var64 = this.h.equals(p0.h);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.h;
        int var2 = Arrays.hashCode(new Object[1]);
        int var3 = super.hashCode();
        return var3;
    }

    public String toString() {
        String var1 = s1$b.b.j(this, 0);
        return var1;
    }
}
