// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.Date;

public class o0 {

    protected final l a;
    protected final d0 b;
    protected final Date c;

    public o0() {
        this(null, null, null);
        return;
    }

    public o0(l p0, d0 p1, Date p2) {
        super();
        this.a = p0;
        this.b = p1;
        Date var1 = d.b(p2);
        this.c = var1;
        return;
    }

    public String a() {
        String var1 = o0$a.b.j(this, true);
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
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = this.c;
        int var1 = Arrays.hashCode(new Object[3]);
        return var1;
    }

    public String toString() {
        String var1 = o0$a.b.j(this, false);
        return var1;
    }
}
