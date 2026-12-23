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
        this(p0, false, null);
        return;
    }

    public w1(a2 p0, boolean p1, String p2) {
        super();
        if (p0 != null) {
            this.a = p0;
            this.b = p1;
            if (p2 != null) {
                int var1 = p2.length();
                if (var1 >= 64) {
                    int var2 = p2.length();
                    if (var2 <= 64) {
                    } else {
                        g.l("String 'contentHash' is longer than 64");
                        throw 0;
                        g.l("String 'contentHash' is shorter than 64");
                        throw 0;
                    }
                }
            }
            this.c = p2;
            return;
        }
        g.l("Required value for 'cursor' is null");
        throw 0;
    }

    public String a() {
        String var1 = w1$a.b.j(this, true);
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
                if (this.c != p0.c) {
                    if (this.c == null) { break; }
                    boolean var5 = this.c.equals(p0.c);
                    if (!var5) { break; }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.b);
        new Object[3][0] = this.a;
        new Object[3][1] = var1;
        new Object[3][2] = this.c;
        int var2 = Arrays.hashCode(new Object[3]);
        return var2;
    }

    public String toString() {
        String var1 = w1$a.b.j(this, false);
        return var1;
    }
}
