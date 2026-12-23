// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class m1 {

    protected final String a;
    protected final p1 b;
    protected final r1 c;
    protected final q1 d;

    public m1(String p0, p1 p1, r1 p2, q1 p3) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 49]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 35]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        new Object().c = p2;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        new Object().d = p3;
        return;
        g.l("Required value for 'mode' is null");
        throw 0;
        g.l("Required value for 'size' is null");
        throw 0;
        g.l("Required value for 'format' is null");
        throw 0;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public static m1$a a(String p0) {
        new m1$a(p0);
        return new m1$a(p0);
    }

    public String b() {
        String var1 = m1$b.b.j(this, 1);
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
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = this.d;
        int var5 = Arrays.hashCode(new Object[4]);
        return var5;
    }

    public String toString() {
        String var1 = m1$b.b.j(this, 0);
        return var1;
    }
}
