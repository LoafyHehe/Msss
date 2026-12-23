// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class b2 {

    protected final a2 a;
    protected final a b;
    protected final String c;

    public b2(a2 p0, a p1) {
        new b2(p0, p1, 0);
        return;
    }

    public b2(a2 p0, a p1, String p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 46]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 36]
        }
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 29]
        }
        int var13 = p2.length();
        if (var13 < 64) {
            // jump to target [offset 15]
        }
        int var17 = p2.length();
        if (var17 > 64) {
            // jump to target [offset 3]
        }
        g.l("String 'contentHash' is longer than 64");
        throw 0;
        g.l("String 'contentHash' is shorter than 64");
        throw 0;
        new Object().c = p2;
        return;
        g.l("Required value for 'commit' is null");
        throw 0;
        g.l("Required value for 'cursor' is null");
        throw 0;
    }

    public String a() {
        String var1 = b2$a.b.j(this, 1);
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
            // jump to target [offset 45]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 29]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 17]
        }
        if (this.c == p0.c) {
            // jump to target [offset 12]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var35 = this.c.equals(p0.c);
        if (var35 == null || var35 == 0) {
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
        String var1 = b2$a.b.j(this, 0);
        return var1;
    }
}
