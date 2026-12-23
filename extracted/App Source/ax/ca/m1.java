// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class m1 {

    protected final String a;
    protected final p1 b;
    protected final r1 c;
    protected final q1 d;

    public m1(String p0, p1 p1, r1 p2, q1 p3) {
        super();
        if (p0 != null) {
            boolean var1 = Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", p0);
            if (var1) {
                this.a = p0;
                if (p1 != null) {
                    this.b = p1;
                    if (p2 != null) {
                        this.c = p2;
                        if (p3 != null) {
                            this.d = p3;
                            return;
                        }
                        g.l("Required value for 'mode' is null");
                        throw 0;
                    }
                    g.l("Required value for 'size' is null");
                    throw 0;
                }
                g.l("Required value for 'format' is null");
                throw 0;
            }
            g.l("String 'path' does not match pattern");
            throw 0;
        }
        g.l("Required value for 'path' is null");
        throw 0;
    }

    public static m1$a a(String p0) {
        m1$a var1 = new m1$a(p0);
        return var1;
    }

    public String b() {
        String var1 = m1$b.b.j(this, true);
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
            if (this.c != p0.c) {
                boolean var6 = this.c.equals(p0.c);
                if (!var6) { break; }
            }
            if (this.d != p0.d) {
                boolean var7 = this.d.equals(p0.d);
                if (var7) {
                } else {
                    return false;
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
        String var1 = m1$b.b.j(this, false);
        return var1;
    }
}
