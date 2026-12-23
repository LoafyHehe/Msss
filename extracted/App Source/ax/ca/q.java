// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class q {

    protected final String a;
    protected final List b;

    public q() {
        this(null, null);
        return;
    }

    public q(String p0, List p1) {
        super();
        this.a = p0;
        if (p1 != null) {
            Iterator var1 = p1.iterator();
            boolean var2 = var1.hasNext();
            if (var2) {
                Object var3 = var1.next();
                if (var3 != null) {
                    continue;
                }
                g.l("An item in list 'exportOptions' is null");
                throw 0;
            }
        }
        this.b = p1;
        return;
    }

    public String a() {
        String var1 = q$a.b.j(this, true);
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
                if (this.b != null) {
                    boolean var5 = this.b.equals(p0.b);
                    if (var5) {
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
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = q$a.b.j(this, false);
        return var1;
    }
}
