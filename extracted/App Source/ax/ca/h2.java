// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class h2 {

    protected final boolean a;
    protected final m2 b;
    protected final String c;

    public h2() {
        this(0, 0, 0);
        return;
    }

    public h2(boolean p0, m2 p1, String p2) {
        super();
        this.a = p0;
        this.b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 30]
        }
        int var7 = p2.length();
        if (var7 < 64) {
            // jump to target [offset 15]
        }
        int var11 = p2.length();
        if (var11 > 64) {
            // jump to target [offset 3]
        }
        g.l("String 'contentHash' is longer than 64");
        throw 0;
        g.l("String 'contentHash' is shorter than 64");
        throw 0;
        this.c = p2;
        return;
    }

    public String a() {
        String var1 = h2$a.b.j(this, 1);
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
            // jump to target [offset 39]
        }
        if (this.a != p0.a) {
            // jump to target [offset 31]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 23]
        }
        boolean var24 = this.b.equals(p0.b);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 17]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var34 = this.c.equals(p0.c);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.a);
        new Object[3][0] = var1;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var5 = Arrays.hashCode(new Object[3]);
        return var5;
    }

    public String toString() {
        String var1 = h2$a.b.j(this, 0);
        return var1;
    }
}
