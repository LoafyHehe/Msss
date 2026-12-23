// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

public class f {

    protected final String a;
    protected final String b;
    protected final String c;
    protected final String d;
    protected final String e;

    public f(String p0, String p1, String p2, String p3, String p4) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 45]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 35]
        }
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 25]
        }
        new Object().c = p2;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 15]
        }
        new Object().d = p3;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 5]
        }
        new Object().e = p4;
        return;
        g.l("Required value for 'abbreviatedName' is null");
        throw 0;
        g.l("Required value for 'displayName' is null");
        throw 0;
        g.l("Required value for 'familiarName' is null");
        throw 0;
        g.l("Required value for 'surname' is null");
        throw 0;
        g.l("Required value for 'givenName' is null");
        throw 0;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        String var1 = f$a.b.j(this, 1);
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
            // jump to target [offset 67]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 51]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 39]
        }
        if (this.c == p0.c) {
            // jump to target [offset 8]
        }
        boolean var32 = this.c.equals(p0.c);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 27]
        }
        if (this.d == p0.d) {
            // jump to target [offset 8]
        }
        boolean var39 = this.d.equals(p0.d);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 15]
        }
        if (this.e == p0.e) {
            // jump to target [offset 10]
        }
        boolean var46 = this.e.equals(p0.e);
        if (var46 == null || var46 == 0) {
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
        array[idx] = this.e;
        int var6 = Arrays.hashCode(new Object[5]);
        return var6;
    }

    public String toString() {
        String var1 = f$a.b.j(this, 0);
        return var1;
    }
}
