// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;

public class s {

    protected final Boolean a;
    protected final String b;
    protected final String c;
    protected final Date d;

    public s() {
        this(null, null, null, null);
        return;
    }

    public s(Boolean p0, String p1, String p2, Date p3) {
        super();
        this.a = p0;
        this.b = p1;
        if (p2 != null) {
            int var1 = p2.length();
            if (var1 >= 40) {
                int var2 = p2.length();
                if (var2 <= 40) {
                } else {
                    g.l("String 'lockholderAccountId' is longer than 40");
                    throw 0;
                    g.l("String 'lockholderAccountId' is shorter than 40");
                    throw 0;
                }
            }
        }
        this.c = p2;
        Date var3 = d.b(p3);
        this.d = var3;
        return;
    }

    public String a() {
        String var1 = s$a.b.j(this, true);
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
                if (this.a == null) { break; }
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
        String var1 = s$a.b.j(this, false);
        return var1;
    }
}
