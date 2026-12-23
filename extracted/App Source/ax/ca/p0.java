// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class p0 {

    protected final String a;
    protected final String b;
    protected final String c;
    protected final String d;
    protected final String e;

    public p0(String p0, String p1, String p2, String p3, String p4) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 30]
        }
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 17]
        }
        boolean var11 = Pattern.matches("[-_0-9a-zA-Z:]+", p3);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        g.l("String 'parentSharedFolderId' does not match pattern");
        throw 0;
        new Object().d = p3;
        new Object().e = p4;
        return;
        g.l("Required value for 'name' is null");
        throw 0;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        String var1 = p0$a.b.j(this, 1);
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
            // jump to target [offset 75]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 59]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 51]
        }
        boolean var28 = this.b.equals(p0.b);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 45]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 37]
        }
        boolean var38 = this.c.equals(p0.c);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 31]
        }
        if (this.d == p0.d) {
            // jump to target [offset 10]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 23]
        }
        boolean var48 = this.d.equals(p0.d);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 17]
        }
        if (this.e == p0.e) {
            // jump to target [offset 12]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 9]
        }
        boolean var58 = this.e.equals(p0.e);
        if (var58 == null || var58 == 0) {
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
        String var1 = p0$a.b.j(this, 0);
        return var1;
    }
}
