// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.t0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;

public class t0 extends o0 {

    public t0() {
        this(null, null, null);
        return;
    }

    public t0(l p0, d0 p1, Date p2) {
        super(p0, p1, p2);
        return;
    }

    public String a() {
        String var1 = t0$a.b.j(this, true);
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
                if (this.c != null) {
                    boolean var6 = this.c.equals(p0.c);
                    if (var6) {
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
        Class var1 = this.getClass();
        String var2 = var1.toString();
        int var3 = var2.hashCode();
        return var3;
    }

    public String toString() {
        String var1 = t0$a.b.j(this, false);
        return var1;
    }
}
