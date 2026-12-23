// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g5.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g5;

public final class b$a {

    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final byte f;
    public final int g;

    public b$a(int p0, String p1, String p2, String p3, boolean p4, int p5) {
        new Object();
        new Object().a = p1;
        new Object().b = p2;
        new Object().c = p4;
        new Object().d = p0;
        new Object().e = p3;
        new Object().f = p5;
        Class var8 = Locale.US.getClass();
        String var9 = p2.toUpperCase(Locale.US);
        Class var10 = var9.getClass();
        boolean var11 = k.F(var9, "INT");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        boolean var15 = k.F(3, "CHAR");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 58]
        }
        boolean var19 = k.F(3, "CLOB");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 50]
        }
        boolean var23 = k.F(3, "TEXT");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        boolean var27 = k.F(3, "BLOB");
        if (var27 == null || var27 == 0) {
            // jump to target [offset 4]
        }
        boolean var31 = k.F(5, "REAL");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 21]
        }
        boolean var35 = k.F(5, "FLOA");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 13]
        }
        boolean var39 = k.F(5, "DOUB");
        if (var39 == null || var39 == 0) {
            // jump to target [offset 3]
        }
        new Object().g = 2;
        return;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        if ((p0 instanceof b$a) != null && (p0 instanceof b$a) != 0) {
            // jump to target [offset 3]
        }
        if (this.d == p0.d) {
            // jump to target [offset 3]
        }
        boolean var10 = this.a.equals(p0.a);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        if (this.c == p0.c) {
            // jump to target [offset 3]
        }
        if (this.f != 1) {
            // jump to target [offset 13]
        }
        if (p0.f != 2) {
            // jump to target [offset 11]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 9]
        }
        boolean var26 = b$a$a.a(this.e, p0.e);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        if (this.f != 2) {
            // jump to target [offset 13]
        }
        if (p0.f != 1) {
            // jump to target [offset 11]
        }
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 9]
        }
        boolean var39 = b$a$a.a(p0.e, this.e);
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 16]
        }
        if (this.f != p0.f) {
            // jump to target [offset 14]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 9]
        }
        boolean var52 = b$a$a.a(this.e, p0.e);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 6]
        }
        if (var52 == null || var52 == 0) {
            // jump to target [offset 3]
        }
        if (this.g != p0.g) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        int var1 = this.a.hashCode();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        return var1;
    }

    public final String toString() {
        new StringBuilder("Column{name='");
        StringBuilder var2 = new StringBuilder("Column{name='").append(this.a);
        StringBuilder var3 = new StringBuilder("Column{name='").append("', type='");
        StringBuilder var4 = new StringBuilder("Column{name='").append(this.b);
        StringBuilder var5 = new StringBuilder("Column{name='").append("', affinity='");
        StringBuilder var6 = new StringBuilder("Column{name='").append(this.g);
        StringBuilder var7 = new StringBuilder("Column{name='").append("', notNull=");
        StringBuilder var8 = new StringBuilder("Column{name='").append(this.c);
        StringBuilder var9 = new StringBuilder("Column{name='").append(", primaryKeyPosition=");
        StringBuilder var10 = new StringBuilder("Column{name='").append(this.d);
        StringBuilder var11 = new StringBuilder("Column{name='").append(", defaultValue='");
        if (this.e != null && this.e != 0) {
            // jump to target [offset 4]
        }
        String var15 = d.e(new StringBuilder("Column{name='"), "undefined", "'}");
        return var15;
    }
}
