// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.ha.b;
import ax.ha.g;

public class d extends i {

    protected final g c;
    protected final b d;

    public d(String p0, String p1, g p2, b p3) {
        new i(p0, p1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        new i(p0, p1).c = p2;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        new i(p0, p1).d = p3;
        return;
        g.l("Required value for 'officeAddinPolicy' is null");
        throw 0;
        g.l("Required value for 'sharingPolicies' is null");
        throw 0;
    }

    public String a() {
        String var1 = d$a.b.j(this, 1);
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
            // jump to target [offset 55]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 39]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 27]
        }
        if (this.c == p0.c) {
            // jump to target [offset 8]
        }
        boolean var32 = this.c.equals(p0.c);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 15]
        }
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        boolean var39 = this.d.equals(p0.d);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.c;
        array[idx] = this.d;
        int var3 = Arrays.hashCode(new Object[2]);
        int var4 = super.hashCode();
        return var4;
    }

    public String toString() {
        String var1 = d$a.b.j(this, 0);
        return var1;
    }
}
