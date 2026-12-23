// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class u0 extends x0 {

    protected final boolean c;
    protected final boolean d;
    protected final boolean e;

    public u0(String p0, String p1) {
        this(p0, p1, false, false, false);
        return;
    }

    public u0(String p0, String p1, boolean p2, boolean p3, boolean p4) {
        super(p0, p1);
        this.c = p2;
        this.d = p3;
        this.e = p4;
        return;
    }

    public String a() {
        String var1 = u0$a.b.j(this, true);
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
            if (this.b != p0.b) {
                boolean var5 = this.b.equals(p0.b);
                if (!var5) { break; }
            }
            if (this.c == p0.c) {
                if (this.d == p0.d) {
                    if (this.e == p0.e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.c);
        Boolean var2 = Boolean.valueOf(this.d);
        Boolean var3 = Boolean.valueOf(this.e);
        new Object[3][0] = var1;
        new Object[3][1] = var2;
        new Object[3][2] = var3;
        int var4 = Arrays.hashCode(new Object[3]);
        int var5 = super.hashCode();
        return ((var5 * var5) + var4);
    }

    public String toString() {
        String var1 = u0$a.b.j(this, false);
        return var1;
    }
}
