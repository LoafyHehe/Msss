// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class g1 {

    protected final String a;
    protected final e1 b;
    protected final b1 c;
    protected final Boolean d;

    public g1(String p0, e1 p1, b1 p2, Boolean p3) {
        super();
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 <= 1000) {
                this.a = p0;
                this.b = p1;
                this.c = p2;
                this.d = p3;
                return;
            }
            g.l("String 'query' is longer than 1000");
            throw 0;
        }
        g.l("Required value for 'query' is null");
        throw 0;
    }

    public static g1$a a(String p0) {
        g1$a var1 = new g1$a(p0);
        return var1;
    }

    public String b() {
        String var1 = g1$b.b.j(this, true);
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
                if (this.b == null) { break; }
                boolean var5 = this.b.equals(p0.b);
                if (!var5) { break; }
            }
            if (this.c != p0.c) {
                if (this.c == null) { break; }
                boolean var6 = this.c.equals(p0.c);
                if (!var6) { break; }
            }
            if (this.d != p0.d) {
                if (this.d != null) {
                    boolean var7 = this.d.equals(p0.d);
                    if (var7) {
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[4][0] = this.a;
        new Object[4][1] = this.b;
        new Object[4][2] = this.c;
        new Object[4][3] = this.d;
        int var1 = Arrays.hashCode(new Object[4]);
        return var1;
    }

    public String toString() {
        String var1 = g1$b.b.j(this, false);
        return var1;
    }
}
