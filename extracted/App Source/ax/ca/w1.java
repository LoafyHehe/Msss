// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.w1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class w1 {

    protected final a2 a;
    protected final boolean b;
    protected final String c;

    public w1(a2 p0) {
        new w1(p0, 0, 0);
        return;
    }

    public w1(a2 p0, boolean p1, String p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 38]
        }
        new Object().a = p0;
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 29]
        }
        int var10 = p2.length();
        if (var10 < 64) {
            // jump to target [offset 15]
        }
        int var14 = p2.length();
        if (var14 > 64) {
            // jump to target [offset 3]
        }
        g.l("String 'contentHash' is longer than 64");
        throw 0;
        g.l("String 'contentHash' is shorter than 64");
        throw 0;
        new Object().c = p2;
        return;
        g.l("Required value for 'cursor' is null");
        throw 0;
    }

    public String a() {
        String var1 = w1$a.b.j(this, 1);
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
            // jump to target [offset 37]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 23]
        }
        if (this.b != p0.b) {
            // jump to target [offset 17]
        }
        if (this.c == p0.c) {
            // jump to target [offset 10]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        boolean var31 = this.c.equals(p0.c);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        array[idx] = this.a;
        array[idx] = var1;
        array[idx] = this.c;
        int var5 = Arrays.hashCode(new Object[3]);
        return var5;
    }

    public String toString() {
        String var1 = w1$a.b.j(this, 0);
        return var1;
    }
}
