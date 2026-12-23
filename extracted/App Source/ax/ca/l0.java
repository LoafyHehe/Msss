// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import java.util.List;

public class l0 {

    protected final List a;
    protected final String b;
    protected final boolean c;

    public l0(List p0, String p1, boolean p2) {
        super();
        if (p0 != null) {
            Iterator var1 = p0.iterator();
            boolean var2 = var1.hasNext();
            if (var2) {
                Object var3 = var1.next();
                if (var3 != null) {
                    continue;
                }
                g.l("An item in list 'entries' is null");
                throw 0;
            }
            this.a = p0;
            if (p1 != null) {
                int var4 = p1.length();
                if (var4 >= 1) {
                    this.b = p1;
                    this.c = p2;
                    return;
                }
                g.l("String 'cursor' is shorter than 1");
                throw 0;
            }
            g.l("Required value for 'cursor' is null");
            throw 0;
        }
        g.l("Required value for 'entries' is null");
        throw 0;
    }

    public String a() {
        return this.b;
    }

    public List b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public String d() {
        String var1 = l0$a.b.j(this, true);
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
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.c);
        new Object[3][0] = this.a;
        new Object[3][1] = this.b;
        new Object[3][2] = var1;
        int var2 = Arrays.hashCode(new Object[3]);
        return var2;
    }

    public String toString() {
        String var1 = l0$a.b.j(this, false);
        return var1;
    }
}
