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
        this(p0, false, false, false, false, true, null, null, null, true);
        return;
    }

    public f0(String p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, Long p6, j1 p7, g p8, boolean p9) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", p0);
            if (var1) {
                this.a = p0;
                this.b = p1;
                this.c = p2;
                this.d = p3;
                this.e = p4;
                this.f = p5;
                if (p6 != null) {
                    long var2 = p6.longValue();
                    if (Long.compare(var2, 1L) >= 0) {
                        long var3 = p6.longValue();
                        if (Long.compare(var3, 2000L) > 0) {
                            g.l("Number 'limit' is larger than 2000L");
                            throw 0;
                            g.l("Number 'limit' is smaller than 1L");
                            throw 0;
                        }
                    }
                }
                this.g = p6;
                this.h = p7;
                this.i = p8;
                this.j = p9;
                return;
            }
            g.l("String 'path' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = f0$a.b.j(this, true);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        Class var1 = p0.getClass();
        Class var2 = this.getClass();
        boolean var3 = var1.equals(var2);
        if (var3) {
            if (this.a != p0.a) {
                boolean var4 = this.a.equals(p0.a);
                if (!var4) { break; }
            }
            if (this.b == p0.b) {
                if (this.c == p0.c) {
                    if (this.d == p0.d) {
                        if (this.e == p0.e) {
                            if (this.f == p0.f) {
                                if (this.g == p0.g) { break; }
                                if (this.g == null) { break; }
                                boolean var5 = this.g.equals(p0.g);
                                if (!var5) { break; }
                                if (this.h == p0.h) { break; }
                                if (this.h == null) { break; }
                                boolean var6 = this.h.equals(p0.h);
                                if (!var6) { break; }
                                if (this.i == p0.i) { break; }
                                if (this.i == null) { break; }
                                boolean var7 = this.i.equals(p0.i);
                                if (!var7) { break; }
                                if (this.j != p0.j) { break; }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        Boolean var2 = Boolean.valueOf(this.c);
        Boolean var3 = Boolean.valueOf(this.d);
        Boolean var4 = Boolean.valueOf(this.e);
        Boolean var5 = Boolean.valueOf(this.f);
        Boolean var6 = Boolean.valueOf(this.j);
        new Object[10][0] = this.a;
        new Object[10][1] = var1;
        new Object[10][2] = var2;
        new Object[10][3] = var3;
        new Object[10][4] = var4;
        new Object[10][5] = var5;
        new Object[10][6] = this.g;
        new Object[10][7] = this.h;
        new Object[10][8] = this.i;
        new Object[10][9] = var6;
        int var7 = Arrays.hashCode(new Object[10]);
        return var7;
    }

    public String toString() {
        String var1 = f0$a.b.j(this, false);
        return var1;
    }
}
