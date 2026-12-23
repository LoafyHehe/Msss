// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class d1 {

    protected final q0 a;
    protected final c1 b;
    protected final List c;

    public d1(q0 p0, c1 p1, List p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 36]
        }
        new Object().a = p0;
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 27]
        }
        Iterator var10 = p2.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 17]
        }
        Object var15 = var10.next();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        g.l("An item in list 'highlightSpans' is null");
        throw 0;
        new Object().c = p2;
        return;
        g.l("Required value for 'metadata' is null");
        throw 0;
    }

    public q0 a() {
        return this.a;
    }

    public String b() {
        String var1 = d1$a.b.j(this, 1);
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
            // jump to target [offset 47]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 31]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 23]
        }
        boolean var28 = this.b.equals(p0.b);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 17]
        }
        if (this.c == p0.c) {
            // jump to target [offset 12]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var38 = this.c.equals(p0.c);
        if (var38 == null || var38 == 0) {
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
        String var1 = d1$a.b.j(this, 0);
        return var1;
    }
}
