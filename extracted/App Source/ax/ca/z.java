// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.g;

class z {

    protected final String a;
    protected final boolean b;
    protected final boolean c;
    protected final boolean d;
    protected final g e;

    public z(String p0) {
        new z(p0, 0, 0, 0, 0);
        return;
    }

    public z(String p0, boolean p1, boolean p2, boolean p3, g p4) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 27]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 13]
        }
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        return;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = z$a.b.j(this, 1);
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
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 35]
        }
        if (this.b != p0.b) {
            // jump to target [offset 29]
        }
        if (this.c != p0.c) {
            // jump to target [offset 23]
        }
        if (this.d != p0.d) {
            // jump to target [offset 17]
        }
        if (this.e == p0.e) {
            // jump to target [offset 10]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 9]
        }
        boolean var37 = this.e.equals(p0.e);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        Boolean var2 = Boolean.valueOf(this.c);
        Boolean var3 = Boolean.valueOf(this.d);
        array[idx] = this.a;
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        array[idx] = this.e;
        int var9 = Arrays.hashCode(new Object[5]);
        return var9;
    }

    public String toString() {
        String var1 = z$a.b.j(this, 0);
        return var1;
    }
}
