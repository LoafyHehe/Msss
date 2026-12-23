// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class g1 {

    protected final String a;
    protected final e1 b;
    protected final b1 c;
    protected final Boolean d;

    public g1(String p0, e1 p1, b1 p2, Boolean p3) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        int var5 = p0.length();
        if (var5 > 1000) {
            // jump to target [offset 11]
        }
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        return;
        g.l("String 'query' is longer than 1000");
        throw 0;
        g.l("Required value for 'query' is null");
        throw 0;
    }

    public static g1$a a(String p0) {
        new g1$a(p0);
        return new g1$a(p0);
    }

    public String b() {
        String var1 = g1$b.b.j(this, 1);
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
            // jump to target [offset 61]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 45]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 37]
        }
        boolean var28 = this.b.equals(p0.b);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 31]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 23]
        }
        boolean var38 = this.c.equals(p0.c);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 17]
        }
        if (this.d == p0.d) {
            // jump to target [offset 12]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 9]
        }
        boolean var48 = this.d.equals(p0.d);
        if (var48 == null || var48 == 0) {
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
        String var1 = g1$b.b.j(this, 0);
        return var1;
    }
}
