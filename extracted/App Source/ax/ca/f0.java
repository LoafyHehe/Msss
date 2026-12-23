// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.aa.g;

class f0 {

    protected final String a;
    protected final boolean b;
    protected final boolean c;
    protected final boolean d;
    protected final boolean e;
    protected final boolean f;
    protected final Long g;
    protected final j1 h;
    protected final g i;
    protected final boolean j;

    public f0(String p0) {
        new f0(p0, 0, 0, 0, 0, 1, 0, 0, 0, 1);
        return;
    }

    public f0(String p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, Long p6, j1 p7, g p8, boolean p9) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 72]
        }
        boolean var5 = Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 58]
        }
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        if (p6 == null || p6 == 0) {
            // jump to target [offset 35]
        }
        long var18 = p6.longValue();
        if (p4 < 0) {
            // jump to target [offset 19]
        }
        long var22 = p6.longValue();
        if (p4 > 0) {
            // jump to target [offset 3]
        }
        g.l("Number 'limit' is larger than 2000L");
        throw 0;
        g.l("Number 'limit' is smaller than 1L");
        throw 0;
        new Object().g = p6;
        new Object().h = p7;
        new Object().i = p8;
        new Object().j = p9;
        return;
        g.l("String 'path' does not match pattern");
        throw 0;
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = f0$a.b.j(this, 1);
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
            // jump to target [offset 95]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 81]
        }
        if (this.b != p0.b) {
            // jump to target [offset 75]
        }
        if (this.c != p0.c) {
            // jump to target [offset 69]
        }
        if (this.d != p0.d) {
            // jump to target [offset 63]
        }
        if (this.e != p0.e) {
            // jump to target [offset 57]
        }
        if (this.f != p0.f) {
            // jump to target [offset 51]
        }
        if (this.g == p0.g) {
            // jump to target [offset 10]
        }
        if (this.g == null || this.g == 0) {
            // jump to target [offset 43]
        }
        boolean var43 = this.g.equals(p0.g);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 37]
        }
        if (this.h == p0.h) {
            // jump to target [offset 10]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 29]
        }
        boolean var53 = this.h.equals(p0.h);
        if (var53 == null || var53 == 0) {
            // jump to target [offset 23]
        }
        if (this.i == p0.i) {
            // jump to target [offset 10]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 15]
        }
        boolean var63 = this.i.equals(p0.i);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 9]
        }
        if (this.j != p0.j) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        Boolean var2 = Boolean.valueOf(this.c);
        Boolean var3 = Boolean.valueOf(this.d);
        Boolean var4 = Boolean.valueOf(this.e);
        Boolean var5 = Boolean.valueOf(this.f);
        Boolean var6 = Boolean.valueOf(this.j);
        array[idx] = this.a;
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        array[idx] = var4;
        array[idx] = var5;
        array[idx] = this.g;
        array[idx] = this.h;
        array[idx] = this.i;
        array[idx] = var6;
        int var17 = Arrays.hashCode(new Object[10]);
        return var17;
    }

    public String toString() {
        String var1 = f0$a.b.j(this, 0);
        return var1;
    }
}
