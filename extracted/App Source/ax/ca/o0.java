// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;

public class o0 {

    protected final l a;
    protected final d0 b;
    protected final Date c;

    public o0() {
        new o0(0, 0, 0);
        return;
    }

    public o0(l p0, d0 p1, Date p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        Date var4 = d.b(p2);
        new Object().c = var4;
        return;
    }

    public String a() {
        String var1 = o0$a.b.j(this, 1);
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
            // jump to target [offset 49]
        }
        if (this.a == p0.a) {
            // jump to target [offset 10]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 37]
        }
        boolean var21 = this.a.equals(p0.a);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 31]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 23]
        }
        boolean var31 = this.b.equals(p0.b);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 17]
        }
        if (this.c == p0.c) {
            // jump to target [offset 12]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var41 = this.c.equals(p0.c);
        if (var41 == null || var41 == 0) {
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
        int var4 = Arrays.hashCode(new Object[3]);
        return var4;
    }

    public String toString() {
        String var1 = o0$a.b.j(this, 0);
        return var1;
    }
}
