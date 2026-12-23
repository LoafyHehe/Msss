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
        this(p0, false, false, false, null);
        return;
    }

    public z(String p0, boolean p1, boolean p2, boolean p3, g p4) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", p0);
            if (var1) {
                this.a = p0;
                this.b = p1;
                this.c = p2;
                this.d = p3;
                this.e = p4;
                return;
            }
            g.l("String 'path' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public String a() {
        String var1 = z$a.b.j(this, true);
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
                        if (this.e != p0.e) {
                            if (this.e == null) { break; }
                            boolean var5 = this.e.equals(p0.e);
                            if (!var5) { break; }
                        }
                        return true;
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
        new Object[5][0] = this.a;
        new Object[5][1] = var1;
        new Object[5][2] = var2;
        new Object[5][3] = var3;
        new Object[5][4] = this.e;
        int var4 = Arrays.hashCode(new Object[5]);
        return var4;
    }

    public String toString() {
        String var1 = z$a.b.j(this, false);
        return var1;
    }
}
