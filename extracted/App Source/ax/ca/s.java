// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;

public class s {

    protected final Boolean a;
    protected final String b;
    protected final String c;
    protected final Date d;

    public s() {
        new s(0, 0, 0, 0);
        return;
    }

    public s(Boolean p0, String p1, String p2, Date p3) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 30]
        }
        int var7 = p2.length();
        if (var7 < 40) {
            // jump to target [offset 15]
        }
        int var11 = p2.length();
        if (var11 > 40) {
            // jump to target [offset 3]
        }
        g.l("String 'lockholderAccountId' is longer than 40");
        throw 0;
        g.l("String 'lockholderAccountId' is shorter than 40");
        throw 0;
        new Object().c = p2;
        Date var20 = d.b(p3);
        new Object().d = var20;
        return;
    }

    public String a() {
        String var1 = s$a.b.j(this, 1);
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
            // jump to target [offset 63]
        }
        if (this.a == p0.a) {
            // jump to target [offset 10]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 51]
        }
        boolean var21 = this.a.equals(p0.a);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 45]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 37]
        }
        boolean var31 = this.b.equals(p0.b);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 31]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 23]
        }
        boolean var41 = this.c.equals(p0.c);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 17]
        }
        if (this.d == p0.d) {
            // jump to target [offset 12]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 9]
        }
        boolean var51 = this.d.equals(p0.d);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = this.d;
        int var5 = Arrays.hashCode(new Object[4]);
        return var5;
    }

    public String toString() {
        String var1 = s$a.b.j(this, 0);
        return var1;
    }
}
