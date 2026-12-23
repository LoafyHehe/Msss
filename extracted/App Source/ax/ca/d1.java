// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class d1 {

    protected final q0 a;
    protected final c1 b;
    protected final List c;

    public d1(q0 p0, c1 p1, List p2) {
        super();
        if (p0 != null) {
            this.a = p0;
            this.b = p1;
            if (p2 != null) {
                Iterator var1 = p2.iterator();
                boolean var2 = var1.hasNext();
                if (var2) {
                    Object var3 = var1.next();
                    if (var3 != null) {
                        continue;
                    }
                    g.l("An item in list 'highlightSpans' is null");
                    throw 0;
                }
            }
            this.c = p2;
            return;
        }
        g.l("Required value for 'metadata' is null");
        throw 0;
    }

    public q0 a() {
        return this.a;
    }

    public String b() {
        String var1 = d1$a.b.j(this, true);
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
        String var1 = d1$a.b.j(this, false);
        return var1;
    }
}
