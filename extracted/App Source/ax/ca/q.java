// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class q {

    protected final String a;
    protected final List b;

    public q() {
        new q(0, 0);
        return;
    }

    public q(String p0, List p1) {
        new Object();
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 28]
        }
        Iterator var6 = p1.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 18]
        }
        Object var11 = var6.next();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'exportOptions' is null");
        throw 0;
        new Object().b = p1;
        return;
    }

    public String a() {
        String var1 = q$a.b.j(this, 1);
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
            // jump to target [offset 35]
        }
        if (this.a == p0.a) {
            // jump to target [offset 10]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 23]
        }
        boolean var21 = this.a.equals(p0.a);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 17]
        }
        if (this.b == p0.b) {
            // jump to target [offset 12]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 9]
        }
        boolean var31 = this.b.equals(p0.b);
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
        String var1 = q$a.b.j(this, 0);
        return var1;
    }
}
