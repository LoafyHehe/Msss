// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;

public class p2 extends o0 {

    protected final Long d;

    public p2() {
        this(null, null, null, null);
        return;
    }

    public p2(l p0, d0 p1, Date p2, Long p3) {
        super(p0, p1, p2);
        this.d = p3;
        return;
    }

    public String a() {
        String var1 = p2$a.b.j(this, true);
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
        new Object[1][0] = this.d;
        int var1 = Arrays.hashCode(new Object[1]);
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = p2$a.b.j(this, false);
        return var1;
    }
}
